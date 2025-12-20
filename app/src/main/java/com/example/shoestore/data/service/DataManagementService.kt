// data/service/DataManagementService.kt

package com.example.shoestore.data.service

import com.example.shoestore.data.model.InsertProfileRequest
import com.example.shoestore.data.model.ProfileResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface DataManagementService {

    @Headers(
        "apikey: $API_KEY",
        "Authorization: Bearer $API_KEY",
        "Prefer: resolution=merge-duplicates"
    )
    @POST("rest/v1/profiles")
    suspend fun upsertProfile(@Body profile: InsertProfileRequest): Response<Unit>

    @GET("rest/v1/profiles")
    suspend fun getProfile(
        @Query("user_id", encoded = true) userId: String
    ): Response<List<ProfileResponse>>

    @GET("rest/v1/products")
    suspend fun getProducts(
        @Query("?select=*", encoded = true) userId: String
    ): Response<List<ProfileResponse>>
}
