package com.example.shoestore.data.model

data class InsertProfileRequest(
    val userId : String,
    val photo : String = "",
    val firstname : String,
    val lastname : String,
    val address : String,
    val phone : String
)