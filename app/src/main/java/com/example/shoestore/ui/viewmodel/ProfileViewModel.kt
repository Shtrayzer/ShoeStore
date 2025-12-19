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
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import java.io.ByteArrayOutputStream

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

    fun loadProfile(userId: String?) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.dataManagementService.getProfile("eq.$userId")
                if (response.isSuccessful && response.body()?.isNotEmpty() == true) {
                    val profile = response.body()?.get(0)
                    viewModelUiState.update { it.copy(
                        firstName = profile?.firstname ?: "",
                        lastname = profile?.lastname ?: "",
                        address = profile?.address ?: "",
                        phone = profile?.phone ?: ""
                    ) }
                }
            } catch (e: Exception) {
                showMessage("Не удалось загрузить профиль: ${e.message}")
            }
        }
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

}