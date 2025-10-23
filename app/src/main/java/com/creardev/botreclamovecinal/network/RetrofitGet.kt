package com.creardev.botreclamovecinal.network

import com.creardev.botreclamovecinal.network.model.ApiResponseGET
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RetrofitGet {

    fun getItems() {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val service = retrofit.create(ApiService::class.java)

        service.getItems().enqueue(object : Callback<ApiResponseGET> {
            override fun onResponse(
                call: Call<ApiResponseGET>,
                response: Response<ApiResponseGET>
            ) {
                if (response.isSuccessful) {
                    val items = response.body()?.data
                    items?.forEach {
                        println("Keyword: ${it.keyword}")
                        println("Image: ${it.image}")
                        println("Detail: ${it.detail}")
                        println("Id: ${it.id}")
                        println("Count: ${it.count}")
                    }
                } else {
                    println("Error: ${response.code()}")
                }

            }

            override fun onFailure(call: Call<ApiResponseGET>, t: Throwable) {
                println("Error: ${t.message}")
            }

        })
    }



    companion object {
        const val BASE_URL = "https://creardev.com.ar/"
    }
}