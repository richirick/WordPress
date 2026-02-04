package com.example.wordpress

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton

class PostDetailActivity : AppCompatActivity() {

    private var isBookmarked = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_post_detail)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.apply {
            title = intent.getStringExtra("post_title") ?: "Заголовок поста"
            setDisplayHomeAsUpEnabled(true)
        }

        // Пример заполнения данных
        findViewById<TextView>(R.id.text_title).text =
            intent.getStringExtra("post_title") ?: "Заголовок поста"

        // Обработка FAB и кнопки (если добавите)
        findViewById<FloatingActionButton>(R.id.fab_comments).setOnClickListener {
            // TODO: CommentsActivity
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.post_detail_menu, menu)
        updateBookmarkIcon(menu?.findItem(R.id.action_bookmark))
        return true
    }

    private fun updateBookmarkIcon(item: MenuItem?) {
        item?.setIcon(if (isBookmarked) R.drawable.outline_bookmark_24 else R.drawable.baseline_bookmark_24)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressed()
                true
            }
            R.id.action_share -> {
                sharePost()
                true
            }
            R.id.action_bookmark -> {
                isBookmarked = !isBookmarked
                updateBookmarkIcon(item)
                true
            }
            R.id.action_report -> {
                Toast.makeText(this, "Жалоба отправлена", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun sharePost() {
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, "Посмотрите этот пост!")
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, "Поделиться")
        startActivity(shareIntent)
    }
}