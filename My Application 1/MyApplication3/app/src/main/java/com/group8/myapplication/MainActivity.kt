package com.group8.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.group8.myapplication.adapter.PostAdapter
import com.group8.myapplication.model.Post

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerPosts: RecyclerView
    private lateinit var fabAdd: FloatingActionButton
    private lateinit var btnAbout: Button
    private lateinit var adapter: PostAdapter
    private var postList = ArrayList<Post>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerPosts = findViewById(R.id.recyclerPosts)
        fabAdd = findViewById(R.id.fabAdd)
        btnAbout = findViewById(R.id.btnAbout)

        adapter = PostAdapter(this, postList) { post ->
            val intent = Intent(this, ViewPostActivity::class.java)
            intent.putExtra("postId", post.id)
            startActivity(intent)
        }

        recyclerPosts.layoutManager = LinearLayoutManager(this)
        recyclerPosts.adapter = adapter

        fabAdd.setOnClickListener {
            startActivity(Intent(this, CreatePostActivity::class.java))
        }

        btnAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadPosts()
    }

    private fun loadPosts() {
        postList.clear()
        val allPosts = PostDatabaseHelper(this).getAllPosts()
        val currentUser = LoginActivity.currentUserId
        if (currentUser != null) {
            postList.addAll(allPosts.filter { it.userId == currentUser })
        }
        adapter.notifyDataSetChanged()
    }
}
