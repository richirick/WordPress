package com.example.wordpress

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.MenuItem
import android.widget.TextView
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.imageview.ShapeableImageView
import com.google.android.material.navigation.NavigationView

abstract class BaseNavigationActivity : AppCompatActivity() {

    protected lateinit var drawerLayout: DrawerLayout
    protected lateinit var navView: NavigationView
    private lateinit var toggle: ActionBarDrawerToggle

    // Настройка Drawer (вызываем в onCreate дочерних классов)
    protected fun setupDrawer(toolbar: Toolbar) {
        drawerLayout = findViewById(R.id.drawer_layout)
        navView = findViewById(R.id.nav_view)

        toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar,
            R.string.open, R.string.close
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        // Обработка кликов в меню
        navView.setNavigationItemSelectedListener { menuItem ->
            handleNavigation(menuItem)
            true
        }

        updateHeaderData()
    }

    // Обновление данных в шапке (Header)
    private fun updateHeaderData() {
        val headerView = navView.getHeaderView(0)
        val imageProfile = headerView.findViewById<ShapeableImageView>(R.id.image_profile)
        val textName = headerView.findViewById<TextView>(R.id.text_name)
        val textEmail = headerView.findViewById<TextView>(R.id.text_email)

        val prefs = getSharedPreferences("user", Context.MODE_PRIVATE)
        val firstName = prefs.getString("first_name", "")
        val lastName = prefs.getString("last_name", "")
        val nickname = prefs.getString("nickname", "Гость")
        val avatarUri = prefs.getString("avatar_uri", null)

        // Отображаем Имя + Фамилия
        val fullName = if (firstName.isNullOrEmpty() && lastName.isNullOrEmpty()) {
            nickname
        } else {
            "$firstName $lastName"
        }
        textName.text = fullName
        textEmail.text = prefs.getString("email", "wp_user@example.com")

        // Загружаем фото
        avatarUri?.let {
            try {
                imageProfile.setImageURI(Uri.parse(it))
            } catch (e: Exception) {
                imageProfile.setImageResource(R.drawable.ic_person)
            }
        }

        // Клик по аватару или имени -> в профиль
        val openProfile = {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(intent)
            drawerLayout.closeDrawer(GravityCompat.START)
        }

        imageProfile.setOnClickListener { openProfile() }
        textName.setOnClickListener { openProfile() }
    }

    private fun handleNavigation(item: MenuItem) {
        val intent = when (item.itemId) {
            R.id.nav_blogs -> Intent(this, BlogsActivity::class.java)
            R.id.nav_categories -> Intent(this, CategoriesActivity::class.java)
            R.id.nav_tags -> Intent(this, TagsActivity::class.java)
            R.id.nav_logout -> {
                logoutUser()
                null
            }
            else -> null
        }

        intent?.let {
            it.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            startActivity(it)
        }
        drawerLayout.closeDrawer(GravityCompat.START)
    }

    private fun logoutUser() {
        getSharedPreferences("user", Context.MODE_PRIVATE).edit().clear().apply()
        val intent = Intent(this, LoginActivity::class.java)
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        startActivity(intent)
        finish()
    }

    // Обновляем данные хедера каждый раз, когда возвращаемся на экран
    override fun onResume() {
        super.onResume()
        if (::navView.isInitialized) {
            updateHeaderData()
        }
    }
}