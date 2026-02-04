package com.example.wordpress

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BlogsActivity : BaseNavigationActivity() {

    private lateinit var blogAdapter: BlogAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_blogs)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Настраиваем бургер и хедер одной командой
        setupDrawer(toolbar)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewBlogs)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Здесь адаптер и данные...
        blogAdapter = BlogAdapter { blog ->
            // При нажатии на блог переходим к его постам
            val intent = Intent(this, BlogPostsActivity::class.java)
            intent.putExtra("BLOG_NAME", blog.name)
            intent.putExtra("BLOG_URL", blog.url)
            startActivity(intent)
        }
        recyclerView.adapter = blogAdapter

        // 5. Загрузка тестового контента
        loadTestBlogs()
    }
    private fun loadTestBlogs() {
        // Тот самый тестовый контент, который должен быть в приложении
        val testData = listOf(
            Blog("Мой личный блог", "my.wordpress.com"),
            Blog("Android Development", "android-dev.blog"),
            Blog("Путешествия по миру", "travel.wp.com"),
            Blog("Кулинарные рецепты", "cooking.blog"),
            Blog("Технологии 2026", "tech-future.com")
        )

        // Передаем данные в адаптер, чтобы они отобразились на экране
        blogAdapter.update(testData)
    }
}