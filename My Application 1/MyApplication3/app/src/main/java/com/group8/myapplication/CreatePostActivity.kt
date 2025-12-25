package com.group8.myapplication

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.group8.myapplication.model.Post
import java.util.*

class CreatePostActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_post)

        val etOrigin: EditText = findViewById(R.id.etOrigin)
        val etDestination: EditText = findViewById(R.id.etDestination)
        val etDate: EditText = findViewById(R.id.etDate)
        val etTime: EditText = findViewById(R.id.etTime)
        val etContact: EditText = findViewById(R.id.etContact)
        val etNotes: EditText = findViewById(R.id.etNotes)
        val btnCreate: Button = findViewById(R.id.btnCreatePost)

        btnCreate.setOnClickListener {
            val origin = etOrigin.text.toString().trim()
            val dest = etDestination.text.toString().trim()

            if (origin.isEmpty() || dest.isEmpty()) {
                Toast.makeText(this, "Origin & Destination required", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val post = Post(
                id = UUID.randomUUID().toString(),
                userId = LoginActivity.currentUserId ?: "",
                origin = origin,
                destination = dest,
                date = etDate.text.toString(),
                time = etTime.text.toString(),
                contact = etContact.text.toString(),
                notes = etNotes.text.toString(),
                timestamp = System.currentTimeMillis()
            )

            PostDatabaseHelper(this).insertPost(post)
            Toast.makeText(this, "Post created", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
