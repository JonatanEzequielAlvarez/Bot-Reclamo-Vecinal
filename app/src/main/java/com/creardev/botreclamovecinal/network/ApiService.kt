package com.creardev.botreclamovecinal.network

import com.creardev.botreclamovecinal.network.model.ApiResponseGET
import okhttp3.MultipartBody
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ApiService {

    @Headers("x-api-key: reqres-free-v1")
    @POST("login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    @GET("instituto/fetch_get")
    fun getItems(): Call<ApiResponseGET>

    @Multipart
    @POST("instituto/fetch_post")
    fun uploadFile(
        @Part archivo: MultipartBody.Part,
        @Part("detail") detail: String,
        @Part("keyword") keyword: String,
    ): Call<Void>
}
