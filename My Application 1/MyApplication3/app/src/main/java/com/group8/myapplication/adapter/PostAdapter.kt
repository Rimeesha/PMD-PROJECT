package com.group8.myapplication.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.group8.myapplication.R
import com.group8.myapplication.model.Post

class PostAdapter(
    private val context: Context,
    private val posts: ArrayList<Post>,
    private val onClick: (Post) -> Unit
) : RecyclerView.Adapter<PostAdapter.VH>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val view = LayoutInflater.from(context).inflate(R.layout.item_post, parent, false)
        return VH(view)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val p = posts[position]

        holder.tvRoute.text = "${p.origin} → ${p.destination}"
        holder.tvDateTime.text = "${p.date} | ${p.time}".trim(' ', '|')
        holder.tvContact.text = p.contact.ifBlank { "No contact" }

        holder.itemView.setOnClickListener { onClick(p) }
    }

    override fun getItemCount(): Int = posts.size

    class VH(view: View) : RecyclerView.ViewHolder(view) {
        val tvRoute: TextView = view.findViewById(R.id.tvRoute)
        val tvDateTime: TextView = view.findViewById(R.id.tvDateTime)
        val tvContact: TextView = view.findViewById(R.id.tvContact)
    }
}
