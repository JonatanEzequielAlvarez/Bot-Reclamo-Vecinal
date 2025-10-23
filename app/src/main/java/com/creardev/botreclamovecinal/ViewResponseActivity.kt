package com.creardev.botreclamovecinal

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.creardev.botreclamovecinal.network.ApiService
import com.creardev.botreclamovecinal.network.RetrofitGet.Companion.BASE_URL
import com.creardev.botreclamovecinal.network.model.ApiResponseGET
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ViewResponseActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_response)

        recyclerView = findViewById(R.id.recyclerViewItems)
        recyclerView.layoutManager = LinearLayoutManager(this)

        getItems()

    }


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
                    if (items != null) {
                        val adapter = ItemAdapter(items)
                        recyclerView.adapter = adapter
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
}