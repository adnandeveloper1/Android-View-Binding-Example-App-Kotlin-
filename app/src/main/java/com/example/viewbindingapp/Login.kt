package com.example.viewbindingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.viewbindingapp.databinding.ActivityLoginBinding

class Login : AppCompatActivity() {

    lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout using View Binding for the login screen
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Sign Up button click → go to MainActivity
        binding.btnSigntext.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // Log In button click
        binding.btnlogin.setOnClickListener {
            if (binding.checkboxlogin.isChecked) {
                // Do something when checked
            } else {
                Toast.makeText(this, "Please Check the Box", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
