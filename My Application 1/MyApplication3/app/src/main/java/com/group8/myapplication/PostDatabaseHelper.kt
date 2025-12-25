package com.group8.myapplication

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.group8.myapplication.model.Post

class PostDatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "posts.db", null, 2) { // increment version to 2

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL("""
            CREATE TABLE posts (
                id TEXT PRIMARY KEY,
                userId TEXT,
                origin TEXT,
                destination TEXT,
                date TEXT,
                time TEXT,
                contact TEXT,
                notes TEXT,
                timestamp LONG
            )
        """.trimIndent())
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS posts")
        onCreate(db)
    }

    fun insertPost(post: Post) {
        val db = writableDatabase
        val cv = ContentValues()
        cv.put("id", post.id)
        cv.put("userId", post.userId) // save userId
        cv.put("origin", post.origin)
        cv.put("destination", post.destination)
        cv.put("date", post.date)
        cv.put("time", post.time)
        cv.put("contact", post.contact)
        cv.put("notes", post.notes)
        cv.put("timestamp", post.timestamp)
        db.insert("posts", null, cv)
    }

    fun getAllPosts(): ArrayList<Post> {
        val list = ArrayList<Post>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM posts ORDER BY timestamp DESC", null)

        while (cursor.moveToNext()) {
            list.add(
                Post(
                    id = cursor.getString(0),
                    userId = cursor.getString(1),
                    origin = cursor.getString(2),
                    destination = cursor.getString(3),
                    date = cursor.getString(4),
                    time = cursor.getString(5),
                    contact = cursor.getString(6),
                    notes = cursor.getString(7),
                    timestamp = cursor.getLong(8)
                )
            )
        }
        cursor.close()
        return list
    }

    fun updatePost(post: Post) {
        val db = writableDatabase
        val cv = ContentValues()
        cv.put("origin", post.origin)
        cv.put("destination", post.destination)
        cv.put("date", post.date)
        cv.put("time", post.time)
        cv.put("contact", post.contact)
        cv.put("notes", post.notes)
        cv.put("timestamp", post.timestamp)
        db.update("posts", cv, "id=?", arrayOf(post.id))
    }

    fun deletePost(id: String) {
        writableDatabase.delete("posts", "id=?", arrayOf(id))
    }
}
