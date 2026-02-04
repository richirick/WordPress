package com.example.wordpress

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class BlogPostsActivity : BaseNavigationActivity() {

    private lateinit var postAdapter: PostAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_blog_post)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Настраиваем Drawer и заголовок
        supportActionBar?.apply {
            // Получаем имя блога. Используй тот же ключ, что и в BlogsActivity
            title = intent.getStringExtra("BLOG_NAME") ?: "Блог"
            setDisplayHomeAsUpEnabled(true)
        }

        findViewById<FloatingActionButton>(R.id.fab_add_post).setOnClickListener {
            // Логика создания поста
        }

        // 1. Инициализируем RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recycler_posts)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 2. Инициализируем адаптер и сохраняем его в переменную класса
        postAdapter = PostAdapter { post ->
            val intent = Intent(this, PostDetailActivity::class.java).apply {
                putExtra("post_title", post.title)
                putExtra("post_author", post.author)
            }
            startActivity(intent)
        }
        recyclerView.adapter = postAdapter

        // 3. Загружаем данные
        loadTestPosts()
    }

    private fun loadTestPosts() {
        // Создаем список по модели Post(title, author, time)
        val testPosts = listOf(
            Post("Первый пост в WordPress", "Админ", "10:00"),
            Post("Как работать с Kotlin", "Иван Иванов", "12:30"),
            Post("Обзор мобильных трендов", "Мария", "Вчера"),
            Post("Настройка темы сайта", "Тех-поддержка", "2 дня назад")
        )
        // Обновляем список в адаптере
        postAdapter.update(testPosts)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_search, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressed()
                true
            }
            R.id.action_search -> {
                // Поиск
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}