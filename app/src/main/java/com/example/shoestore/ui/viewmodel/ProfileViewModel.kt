package com.example.shoestore.ui.viewmodel

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shoestore.data.RetrofitInstance
import com.example.shoestore.data.model.InsertProfileRequest
import com.example.shoestore.data.model.SignInRequest
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class ProfileViewModel : ViewModel() {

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

    fun insertProfile(insertProfileRequest: InsertProfileRequest, context : Context) {
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.dataManagementService.insertProfile(insertProfileRequest)
                if (response.isSuccessful) {
                    showMessage(title = "Успех", text = "Сохранение профиля пользователя произошло успешно")
                } else {
                    showMessage(title = "Ошибка", text = "Не удалось сохранить профиль пользователя ${response.raw()}")
                }
            } catch (e: Exception) {
                val errorText: String = e.message.toString()
                showMessage("Ошибка: $errorText", title = "Ошибка сохранения профиля")
            } finally {
                //viewModelIsLoading.value = false
            }
        }
    }
}