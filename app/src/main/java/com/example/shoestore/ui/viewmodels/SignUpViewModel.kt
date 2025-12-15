package com.example.shoestore.ui.viewmodels

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.State

class SignUpViewModel : ViewModel() {
    private val viewModelShowDialog = mutableStateOf(false)
    val showDialog: State<Boolean> = viewModelShowDialog

    private val viewModelDialogText = mutableStateOf("")
    val dialogText: State<String> = viewModelDialogText

    fun showError(text: String) {
        viewModelDialogText.value = text
        viewModelShowDialog.value = true
    }

    fun hideDialog() {
        viewModelShowDialog.value = false
    }
}