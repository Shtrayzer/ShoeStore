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
        val sharedPreferences: SharedPreferences = context.getSharedPreferences(
            "my_app_preferences",
            Context.MODE_PRIVATE
        )
        val userId = sharedPreferences.getString("userId", null)
        viewModelScope.launch {
            try {
                val response = RetrofitInstance.dataManagementService.insertProfile(insertProfileRequest)
                if (response.isSuccessful) {
                    Log.d("ProfileViewModel", "Работает")
//                    response.body()?.let {
//                        response.body()?.let {
//
//                        }
//                    }
                } /* else {
                    if(signInRequest.email.isNotEmpty() && signInRequest.password.isNotEmpty())
                        showError("Введены некорректные данные пользователя! Попробуйте ещё разочек", title = "Ошибка")
                    else
                        showError("Должны быть заполнены все поля")
                } */
            } catch (e: Exception) {
                val errorText: String = e.message.toString()
                //showError("Ошибка: $errorText", title = "Ошибка авторизации")
            } finally {
                //viewModelIsLoading.value = false
            }
        }
    }
}