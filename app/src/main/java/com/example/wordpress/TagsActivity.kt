package com.example.wordpress

import android.os.Bundle
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TagsActivity : BaseNavigationActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tags)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        setupDrawer(toolbar)

        val recycler = findViewById<RecyclerView>(R.id.recyclerTags)
        recycler.layoutManager = LinearLayoutManager(this)

        val tags = listOf(
            Tag(1, "#android", 10),
            Tag(2, "#kotlin", 7),
            Tag(3, "#ui", 4)
        )
        recycler.adapter = TagsAdapter(tags)
    }
}