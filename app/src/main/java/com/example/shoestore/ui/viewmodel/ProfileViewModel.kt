package com.example.shoestore.ui.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import android.graphics.Bitmap
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow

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
}