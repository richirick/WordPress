package com.example.wordpress

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class Blog(val name: String, val url: String)

class BlogAdapter(private val onBlogClick: (Blog) -> Unit) : RecyclerView.Adapter<BlogAdapter.VH>() {
    private val blogs = mutableListOf<Blog>()

    fun update(blogs: List<Blog>) {
        this.blogs.clear()
        this.blogs.addAll(blogs)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_blog, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val blog = blogs[position]
        holder.bind(blog)
    }

    override fun getItemCount() = blogs.size

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val name = itemView.findViewById<TextView>(R.id.textViewBlogName)
        private val url = itemView.findViewById<TextView>(R.id.textViewBlogUrl)

        fun bind(blog: Blog) {
            name.text = blog.name
            url.text = blog.url
            itemView.setOnClickListener { onBlogClick(blog) }
        }
    }
}