package com.example.wordpress

import android.os.Bundle
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CategoriesActivity : BaseNavigationActivity() { // Наследуемся от базового класса с меню

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_categories)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Эта функция из BaseNavActivity настроит DrawerLayout и NavigationView
        setupDrawer(toolbar)

        val recycler = findViewById<RecyclerView>(R.id.recyclerCategories)
        recycler.layoutManager = LinearLayoutManager(this)

        val categories = listOf(
            Category(1, "Новости", 12),
            Category(2, "Android", 8),
            Category(3, "Дизайн", 5)
        )
        recycler.adapter = CategoriesAdapter(categories)
    }
}