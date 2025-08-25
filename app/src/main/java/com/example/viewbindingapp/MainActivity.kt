package com.example.viewbindingapp

import android.app.DatePickerDialog
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.viewbindingapp.databinding.ActivityMainBinding
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate the layout using View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Navigate to Login screen
        binding.textlogin.setOnClickListener {
            val intent = Intent(applicationContext, Login::class.java)
            startActivity(intent)
        }

        // Sign Up button click
        binding.btnSignup.setOnClickListener {
            if (binding.Checkboxsignup.isChecked) {
                // Do something when checkbox is checked
            } else {
                binding.Checkboxsignup.buttonTintList = ColorStateList.valueOf(Color.RED)
                Toast.makeText(this, "Please Check the Box", Toast.LENGTH_SHORT).show()
            }
        }

        // Date of Birth - Open Date Picker
        binding.etDob.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePicker = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val date = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    binding.etDob.setText(date)
                },
                year,
                month,
                day
            )
            datePicker.show()
        }
    }
}
