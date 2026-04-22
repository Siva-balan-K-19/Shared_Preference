package com.example.myapplication

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var etName: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etAge: TextInputEditText
    private lateinit var rgFavouriteColour: RadioGroup
    private lateinit var etBiography: TextInputEditText
    private lateinit var btnSave: Button

    private val sharedPrefs by lazy { getSharedPreferences("user_profile", Context.MODE_PRIVATE) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initViews()
        loadProfile()

        btnSave.setOnClickListener {
            saveProfile()
        }
    }

    private fun initViews() {
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etAge = findViewById(R.id.etAge)
        rgFavouriteColour = findViewById(R.id.rgFavouriteColour)
        etBiography = findViewById(R.id.etBiography)
        btnSave = findViewById(R.id.btnSave)
    }

    private fun loadProfile() {
        etName.setText(sharedPrefs.getString("name", ""))
        etEmail.setText(sharedPrefs.getString("email", ""))
        etAge.setText(sharedPrefs.getString("age", ""))
        etBiography.setText(sharedPrefs.getString("biography", ""))

        val colorId = sharedPrefs.getInt("favourite_colour_id", -1)
        if (colorId != -1) {
            rgFavouriteColour.check(colorId)
        }
    }

    private fun saveProfile() {
        val name = etName.text.toString()
        val email = etEmail.text.toString()
        val age = etAge.text.toString()
        val biography = etBiography.text.toString()
        val selectedColorId = rgFavouriteColour.checkedRadioButtonId

        sharedPrefs.edit {
            putString("name", name)
            putString("email", email)
            putString("age", age)
            putString("biography", biography)
            putInt("favourite_colour_id", selectedColorId)
        }

        Toast.makeText(this, "Profile Saved", Toast.LENGTH_SHORT).show()
    }
}