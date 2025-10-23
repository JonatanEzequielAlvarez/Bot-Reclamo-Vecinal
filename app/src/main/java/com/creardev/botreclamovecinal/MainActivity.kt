package com.creardev.botreclamovecinal

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.creardev.botreclamovecinal.network.LoginRequest
import com.creardev.botreclamovecinal.network.LoginResponse
import com.creardev.botreclamovecinal.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private val textView: TextView by lazy { findViewById(R.id.helloWorld) }
    private val btnAceptar: Button by lazy { findViewById(R.id.btnAceptar) }
    private val etEmail: EditText by lazy { findViewById(R.id.etEmail) }
    private val etPassword: EditText by lazy { findViewById(R.id.edPassword) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        textView.text = "Ingrese sus credenciales"

        getSession()

        btnAceptar.setOnClickListener {
            validateFields()
        }
    }

    private fun validateFields() {
        if (etEmail.text.isNullOrEmpty()) {
            etEmail.error = "El campo email es requerido"
        }
        if (etPassword.text.isNullOrEmpty()) {
            etPassword.error = "El campo password es requerido"
        }

        val email = etEmail.text.toString()
        val password = etPassword.text.toString()
        if (email.isNotBlank() && password.isNotBlank()) {
            doLogin(email, password)
        }
    }

    private fun saveSesion(token: String) {
        // Guardar sesion y token en SharedPreferences
        val prefs: SharedPreferences = this.getSharedPreferences("session", MODE_PRIVATE)
        val editor: SharedPreferences.Editor = prefs.edit()
        editor.putBoolean("session", true)
        editor.putString("TOKEN", token)
        editor.apply()

        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
        finish()
    }

    private fun getSession() {
        val prefs : SharedPreferences = this.getSharedPreferences("session", MODE_PRIVATE)
        val session = prefs.getBoolean("session", false)
        Log.d("session", session.toString())
        if (session) {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun textChange() {
        textView.text = "Botón presionado 2"
    }

    private fun doLogin(email: String, password: String) {
        val request = LoginRequest(email = email, password = password)
        RetrofitClient.instance.login(request).enqueue(object : Callback<LoginResponse> {
            override fun onResponse(call: Call<LoginResponse>, response: Response<LoginResponse>) {
                if (response.isSuccessful) {
                    val body = response.body()
                    val token = body?.token
                    if (!token.isNullOrBlank()) {
                        Toast.makeText(this@MainActivity, "Login exitoso", Toast.LENGTH_SHORT).show()
                        saveSesion(token)
                    } else {
                        Toast.makeText(this@MainActivity, "Respuesta inválida", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "Error en login (${response.code()})", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<LoginResponse>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Fallo: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}