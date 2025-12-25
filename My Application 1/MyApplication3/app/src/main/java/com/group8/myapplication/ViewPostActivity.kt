package com.group8.myapplication

import android.app.AlertDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.group8.myapplication.model.Post

class ViewPostActivity : AppCompatActivity() {

    private lateinit var post: Post
    private lateinit var db: PostDatabaseHelper

    private lateinit var tvRoute: TextView
    private lateinit var tvDate: TextView
    private lateinit var tvContact: TextView
    private lateinit var tvNotes: TextView
    private lateinit var btnEdit: Button
    private lateinit var btnDelete: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_post)

        db = PostDatabaseHelper(this)

        val postId = intent.getStringExtra("postId") ?: return
        post = db.getAllPosts().find { it.id == postId } ?: return

        tvRoute = findViewById(R.id.tvRouteFull)
        tvDate = findViewById(R.id.tvDateTimeFull)
        tvContact = findViewById(R.id.tvContactFull)
        tvNotes = findViewById(R.id.tvNotesFull)
        btnEdit = findViewById(R.id.btnEdit)
        btnDelete = findViewById(R.id.btnDelete)

        showPostDetails()

        // =======================
        // DELETE BUTTON
        // =======================
        btnDelete.setOnClickListener {
            if (post.userId != LoginActivity.currentUserId) {
                Toast.makeText(this, "You cannot delete others' posts", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            AlertDialog.Builder(this)
                .setTitle("Delete Post")
                .setMessage("Are you sure?")
                .setPositiveButton("Delete") { _, _ ->
                    db.deletePost(post.id)
                    Toast.makeText(this, "Post deleted", Toast.LENGTH_SHORT).show()
                    finish()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }

        // =======================
        // EDIT BUTTON
        // =======================
        btnEdit.setOnClickListener {
            if (post.userId != LoginActivity.currentUserId) {
                Toast.makeText(this, "You cannot edit others' posts", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Create editable fields using AlertDialog
            val layout = LinearLayout(this)
            layout.orientation = LinearLayout.VERTICAL
            val etOrigin = EditText(this)
            etOrigin.hint = "Origin"
            etOrigin.setText(post.origin)
            val etDestination = EditText(this)
            etDestination.hint = "Destination"
            etDestination.setText(post.destination)
            val etDate = EditText(this)
            etDate.hint = "Date"
            etDate.setText(post.date)
            val etTime = EditText(this)
            etTime.hint = "Time"
            etTime.setText(post.time)
            val etContact = EditText(this)
            etContact.hint = "Contact"
            etContact.setText(post.contact)
            val etNotes = EditText(this)
            etNotes.hint = "Notes"
            etNotes.setText(post.notes)

            layout.addView(etOrigin)
            layout.addView(etDestination)
            layout.addView(etDate)
            layout.addView(etTime)
            layout.addView(etContact)
            layout.addView(etNotes)

            AlertDialog.Builder(this)
                .setTitle("Edit Post")
                .setView(layout)
                .setPositiveButton("Save") { _, _ ->
                    // Update post object
                    post = post.copy(
                        origin = etOrigin.text.toString(),
                        destination = etDestination.text.toString(),
                        date = etDate.text.toString(),
                        time = etTime.text.toString(),
                        contact = etContact.text.toString(),
                        notes = etNotes.text.toString(),
                        timestamp = System.currentTimeMillis()
                    )
                    // Save to database
                    db.updatePost(post)
                    Toast.makeText(this, "Post updated", Toast.LENGTH_SHORT).show()
                    // Refresh UI
                    showPostDetails()
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }

    private fun showPostDetails() {
        tvRoute.text = "${post.origin} → ${post.destination}"
        tvDate.text = "${post.date} | ${post.time}"
        tvContact.text = post.contact
        tvNotes.text = post.notes
    }
}
