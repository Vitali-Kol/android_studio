package com.example.esimenerakendus1.feature_blog

import androidx.lifecycle.ViewModel
import com.example.esimenerakendus1.data.BlogPost


class BlogViewModel : ViewModel() {
    val posts = mutableListOf<BlogPost>()

    fun addPost(title: String, content: String) {
        val cleanTitle = title.trim()
        val cleanContent = content.trim()
        if (cleanTitle.isEmpty() || cleanContent.isEmpty()) return

        posts.add(
            0,
            BlogPost(
                id = System.currentTimeMillis(),
                title = cleanTitle,
                content = cleanContent,
                createdAt = System.currentTimeMillis()
            )
        )
    }
}