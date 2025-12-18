// data/service/DataManagementService.kt

package com.example.shoestore.data.service

import com.example.shoestore.data.model.InsertProfileRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface DataManagementService {

    @Headers(
        "apikey: $API_KEY",
        "Authorization: Bearer $API_KEY",
        "Prefer: resolution=merge-duplicates"
    )
    @POST("rest/v1/profiles")
    suspend fun upsertProfile(@Body profile: InsertProfileRequest): Response<Unit>
}
