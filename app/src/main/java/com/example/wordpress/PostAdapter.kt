package com.example.wordpress

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Твоя модель данных
class Post(val title: String, val author: String, val time: String)

class PostAdapter(private val onPostClick: (Post) -> Unit) : RecyclerView.Adapter<PostAdapter.VH>() {
    private val posts = mutableListOf<Post>()

    fun update(posts: List<Post>) {
        this.posts.clear()
        this.posts.addAll(posts)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(posts[position])
    }

    override fun getItemCount() = posts.size

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // Связываем с ID, которые ты указал
        private val author = itemView.findViewById<TextView>(R.id.text_author)
        private val time = itemView.findViewById<TextView>(R.id.text_time)
        private val title = itemView.findViewById<TextView>(R.id.text_title)

        fun bind(post: Post) {
            author.text = post.author
            time.text = post.time
            title.text = post.title

            // Установка клика на весь элемент
            itemView.setOnClickListener { onPostClick(post) }
        }
    }
}