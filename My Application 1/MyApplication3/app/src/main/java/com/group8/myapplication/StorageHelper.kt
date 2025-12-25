package com.group8.myapplication

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.group8.myapplication.model.Post

object StorageHelper {

    private const val PREFS = "commuter_prefs"
    private const val KEY_POSTS = "posts"
    private val gson = Gson()

    fun savePosts(context: Context, posts: List<Post>) {
        val sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val editor = sp.edit()
        val json = gson.toJson(posts)
        editor.putString(KEY_POSTS, json)
        editor.apply()
    }

    fun loadPosts(context: Context): ArrayList<Post> {
        val sp = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val json = sp.getString(KEY_POSTS, null) ?: return ArrayList()
        val type = object : TypeToken<ArrayList<Post>>() {}.type
        return gson.fromJson(json, type)
    }
}
