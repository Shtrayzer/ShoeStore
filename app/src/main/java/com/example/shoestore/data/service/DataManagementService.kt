package com.example.shoestore.data.service

import com.example.shoestore.data.model.InsertProfileRequest
import com.example.shoestore.data.model.SignUpRequest
import com.example.shoestore.data.model.SignUpResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST


interface DataManagementService {
    @Headers(
        "apikey: $API_KEY",
        "Authorization: Bearer $API_KEY"
    )
    @POST(value = "rest/v1/profiles")
    suspend fun insertProfile(@Body insertProfileRequest: InsertProfileRequest) : Response<Unit>
}