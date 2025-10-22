package com.ananda.pertemuan3_pmob
import android.content.Intent

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val fullName = findViewById<EditText>(R.id.etFullName)
        val username = findViewById<EditText>(R.id.etUsername)
        val age = findViewById<EditText>(R.id.etAge)
        val email = findViewById<EditText>(R.id.etEmail)
        val genderGroup = findViewById<RadioGroup>(R.id.rgGender)
        val password = findViewById<EditText>(R.id.etPassword)
        val confirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val selectedGenderId = genderGroup.checkedRadioButtonId
            val selectedGender = findViewById<RadioButton>(selectedGenderId)?.text.toString()

            // Pastikan password cocok
            if (password.text.toString() == confirmPassword.text.toString()) {
                val intent = Intent(this, ResultActivity2::class.java)
                intent.putExtra("fullName", fullName.text.toString())
                intent.putExtra("username", username.text.toString())
                intent.putExtra("age", age.text.toString())
                intent.putExtra("email", email.text.toString())
                intent.putExtra("gender", selectedGender)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
