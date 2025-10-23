package com.creardev.botreclamovecinal

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.creardev.botreclamovecinal.network.RetrofitGet

class HomeActivity : AppCompatActivity() {

    private val logoutButton : Button by lazy { findViewById(R.id.btnLogout) }
    private val welcomeText : TextView by lazy { findViewById(R.id.user_welcome) }
    private val listButton : Button by lazy { findViewById(R.id.btnList) }
    private val btnCamera : Button by lazy { findViewById(R.id.btnCamera) }

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        RetrofitGet().getItems()


        // Show token from SharedPreferences
        val prefs: SharedPreferences = this.getSharedPreferences("session", MODE_PRIVATE)
        val token = prefs.getString("TOKEN", "")
        welcomeText.text = "Bienvenido, tu token es: $token"

        logoutButton.setOnClickListener {
            // Borrar la sesion
            val prefs : SharedPreferences = this.getSharedPreferences("session", MODE_PRIVATE)
            val editor : SharedPreferences.Editor = prefs.edit()
            editor.clear().apply()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        listButton.setOnClickListener {
            val intent = Intent(this, ViewResponseActivity::class.java)
            startActivity(intent)
        }

        btnCamera.setOnClickListener {
            val intent = Intent(this, CameraUploadActivity::class.java)
            startActivity(intent)
        }
    }
}