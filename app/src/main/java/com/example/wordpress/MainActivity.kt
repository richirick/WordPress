package com.example.wordpress

import android.os.Bundle
import androidx.appcompat.widget.Toolbar

class MainActivity : BaseNavigationActivity() {

     // Для главной можно 0 или спец. ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Одной строчкой запускаем всю навигацию!
        setupDrawer(toolbar)
    }
}