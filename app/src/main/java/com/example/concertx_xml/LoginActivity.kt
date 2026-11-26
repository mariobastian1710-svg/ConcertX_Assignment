package com.example.concertx_xml

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity {
    private lateinit var usernameET: EditText
    private lateinit var passwordET: EditText
    private lateinit var loginBTN: Button

    fun init() {
        usernameET = findViewById<EditText>(R.id.usernameET)
        passwordET = findViewById<EditText>(R.id.passwordET)
        loginBTN = findViewById<Button>(R.id.loginBTN)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        init()

        val database = DatabaseHelper(this)
        loginBTN.setOnClickListener {
            val username = usernameET.text.toString()
            val password = passwordET.text.toString()
        }

        // database validation fails
        if(!user in users) {
            Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show()
        }
    }
}