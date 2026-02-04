package com.example.wordpress

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.imageview.ShapeableImageView
import com.google.android.material.textfield.TextInputEditText

class ProfileActivity : AppCompatActivity() {

    private lateinit var ivProfile: ShapeableImageView
    private lateinit var editTextFirstName: TextInputEditText
    private lateinit var editTextSecondName: TextInputEditText
    private lateinit var editTextNickName: TextInputEditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.profile_activity)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            title = "Профиль"
            setDisplayHomeAsUpEnabled(true)
        }

        ivProfile = findViewById(R.id.iv_profile)
        editTextFirstName = findViewById(R.id.editTextFirstName)
        editTextSecondName = findViewById(R.id.editTextSecondtName)
        editTextNickName = findViewById(R.id.editTextNickName)

        loadData()

        findViewById<ImageButton>(R.id.btn_change_photo).setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK).apply { type = "image/*" }
            startActivityForResult(intent, 1001)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK && requestCode == 1001) {
            data?.data?.let { uri ->
                ivProfile.setImageURI(uri)
                getSharedPreferences("user", Context.MODE_PRIVATE).edit()
                    .putString("avatar_uri", uri.toString()).apply()
            }
        }
    }

    private fun loadData() {
        val prefs = getSharedPreferences("user", Context.MODE_PRIVATE)
        editTextFirstName.setText(prefs.getString("first_name", ""))
        editTextSecondName.setText(prefs.getString("last_name", ""))
        editTextNickName.setText(prefs.getString("nickname", ""))
        prefs.getString("avatar_uri", null)?.let { ivProfile.setImageURI(Uri.parse(it)) }
    }

    private fun saveData() {
        getSharedPreferences("user", Context.MODE_PRIVATE).edit().apply {
            putString("first_name", editTextFirstName.text.toString())
            putString("last_name", editTextSecondName.text.toString())
            putString("nickname", editTextNickName.text.toString())
            apply()
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            saveData()
            val intent = Intent(this, BlogsActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onBackPressed() {
        saveData()
        super.onBackPressed()
    }
}