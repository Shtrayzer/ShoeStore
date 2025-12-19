package com.example.shoestore.ui.viewmodel

import android.content.Context
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoestore.data.RetrofitInstance
import com.example.shoestore.data.model.InsertProfileRequest
import com.example.shoestore.data.model.ProfileResponse
import com.example.shoestore.data.service.API_KEY
import com.google.gson.Gson
import com.google.gson.JsonSyntaxException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.ByteArrayOutputStream
import java.io.IOException
import java.net.InetSocketAddress
import java.net.Proxy
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.TimeUnit
import javax.net.ssl.SSLException

data class ProfileUiState(
    val firstName: String = "",
    val lastname: String = "",
    val phone: String = "",
    val address: String = "",
    val avatarUrl: String? = null,
    val isLoading: Boolean = false,
    val message: String? = null
)

class ProfileViewModel : ViewModel() {
    private val viewModelUiState = MutableStateFlow(ProfileUiState(isLoading = true))
    val uiState: StateFlow<ProfileUiState> = viewModelUiState
    private val viewModelShowDialog = mutableStateOf(false)
    val showDialog: State<Boolean> = viewModelShowDialog

    private val viewModelDialogText = mutableStateOf("")
    val dialogText: State<String> = viewModelDialogText

    private val viewModelDialogTitle = mutableStateOf("")
    val dialogTitle: State<String> = viewModelDialogTitle

    fun showMessage(text: String, title: String = "Внимание") {
        viewModelDialogText.value = text
        viewModelDialogTitle.value = title
        viewModelShowDialog.value = true
    }

    fun hideDialog() {
        viewModelShowDialog.value = false
    }

    private val viewModelProfileImage = mutableStateOf<Bitmap?>(null)
    val profileImage: State<Bitmap?> = viewModelProfileImage
    private val viewModelUiEvent = Channel<UiEvent>()
    val uiEvent: Flow<UiEvent> = viewModelUiEvent.receiveAsFlow()

    open class UiEvent {
        object OpenCamera : UiEvent()
        data class ImageLoaded(val bitmap: Bitmap) : UiEvent()
    }

    fun onOpenCamera() {
        viewModelUiEvent.trySend(UiEvent.OpenCamera)
    }

    fun saveProfileImage(bitmap: Bitmap) {
        viewModelProfileImage.value = bitmap
        viewModelUiEvent.trySend(UiEvent.ImageLoaded(bitmap))
    }


    fun upsertProfileWithPhoto(
        userId: String,
        firstname: String,
        lastname: String,
        address: String,
        phone: String,
        context: Context
    ) {
        viewModelScope.launch {
            try {
                Log.d("ProfileVM", "Начало upsert. userId = $userId")

                var photoUrl: String? = null
                val bitmap = profileImage.value

                if (bitmap != null) {
                    val outputStream = ByteArrayOutputStream()
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
                    val bytes = outputStream.toByteArray()

                    val fileName = "profile_$userId.jpg"

                    val mediaType = "image/jpeg".toMediaType()
                    val filePart = MultipartBody.Part.createFormData(
                        name = "file",
                        filename = fileName,
                        body = RequestBody.create(mediaType, bytes)
                    )

                    val response = RetrofitInstance.storageService.uploadPhoto(fileName, filePart)

                    if (!response.isSuccessful) {
                        response.errorBody()?.string()?.let { errorBody ->
                            Log.e("Upload", "Error body: $errorBody")
                        }
                    }

                    Log.d("Upload", "Код: ${response.code()}, Сообщение: ${response.message()}")

                    if (response.isSuccessful) {
                        photoUrl = "https://hgpmkdoyhscaubrwsjpg.supabase.co/storage/v1/object/public/avatars/$fileName"
                        Log.d("Upload", "Фото загружено: $photoUrl")
                    } else {
                        showMessage("Фото не загружено: ${response.message()}", "Ошибка")
                    }
                }

                val request = InsertProfileRequest(
                    userId = userId,
                    firstname = firstname,
                    lastname = lastname,
                    address = address,
                    phone = phone,
                    photo = photoUrl
                )

                val upsertResponse = RetrofitInstance.dataManagementService.upsertProfile(request)

                Log.d("Upsert", "Код: ${upsertResponse.code()}, Успешно: ${upsertResponse.isSuccessful}")

                if (upsertResponse.isSuccessful) {
                    showMessage("Профиль и фото сохранены", "Успех")
                } else {
                    showMessage("Ошибка профиля: ${upsertResponse.message()}", "Ошибка")
                }

            } catch (e: Exception) {
                Log.e("ProfileVM", "Ошибка", e)
                showMessage("Ошибка: ${e.message}", "Ошибка")
            }
        }
    }

    //private val proxy = Proxy(Proxy.Type.HTTP, InetSocketAddress("10.207.106.71", 3128))

    fun loadProfile(userId: String?) {
        viewModelScope.launch {
            viewModelUiState.update { it.copy(isLoading = true) }

            if (userId.isNullOrEmpty()) {
                Log.e("loadProfile", "userId is null or empty")
                viewModelUiState.update { it.copy(isLoading = false) }
                return@launch
            }

            val request = Request.Builder()
                .url("https://hgpmkdoyhscaubrwsjpg.supabase.co/rest/v1/profiles?user_id=eq.$userId")
                .get()
                .addHeader("apikey", API_KEY)
                .addHeader("Authorization", "Bearer $API_KEY") // Добавьте эту строку
                .build()

            val client = OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
//                .proxy(proxy)
                .build()

            try {
                val response = withContext(Dispatchers.IO) {
                    client.newCall(request).execute()
                }

                Log.d("loadProfile", "HTTP Code: ${response.code}")

                if (!response.isSuccessful) {
                    Log.e("loadProfile", "Server error: ${response.code}")
                    viewModelUiState.update { it.copy(isLoading = false) }
                    return@launch
                }

                val body = response.body?.string()

                if (body.isNullOrBlank()) {
                    Log.d("loadProfile", "Profile not found, creating new one")
                    // Профиль не найден - это нормально, оставляем пустые поля
                    viewModelUiState.update {
                        it.copy(
                            firstName = "",
                            lastname = "",
                            address = "",
                            phone = "",
                            isLoading = false
                        )
                    }
                    return@launch
                }

                // Парсим JSON
                val gson = Gson()
                val profiles: Array<ProfileResponse> = gson.fromJson(body, Array<ProfileResponse>::class.java)

                if (profiles.isEmpty()) {
                    Log.d("loadProfile", "No profile found in array")
                    viewModelUiState.update {
                        it.copy(
                            firstName = "",
                            lastname = "",
                            address = "",
                            phone = "",
                            isLoading = false
                        )
                    }
                    return@launch
                }

                val profile = profiles[0]

                viewModelUiState.update {
                    it.copy(
                        firstName = profile.firstname ?: "",
                        lastname = profile.lastname ?: "",
                        address = profile.address ?: "",
                        phone = profile.phone ?: "",
                        avatarUrl = profile.photo,
                        isLoading = false
                    )
                }

                Log.d("loadProfile", "Profile loaded successfully: $profile")

            } catch (e: Exception) {
                Log.e("loadProfile", "Error: ${e.message}", e)
                viewModelUiState.update { it.copy(isLoading = false) }
                showMessage("Ошибка загрузки профиля: ${e.message}", "Ошибка")
            }
        }
    }


}