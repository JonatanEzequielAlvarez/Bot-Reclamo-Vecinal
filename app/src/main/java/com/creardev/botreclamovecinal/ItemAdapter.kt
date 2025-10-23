package com.creardev.botreclamovecinal

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.creardev.botreclamovecinal.network.model.Item

class ItemAdapter(private val items: List<Item>):
    RecyclerView.Adapter<ItemAdapter.ItemViewHolder>() {

    inner class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imageViewItem: ImageView = itemView.findViewById(R.id.imageViewItem)
        val textViewKeyword: TextView = itemView.findViewById(R.id.textViewKeyword)
        val textViewDetail: TextView = itemView.findViewById(R.id.textViewDetail)
        val textViewId: TextView = itemView.findViewById(R.id.textViewId)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_list_layout, parent, false)
        return ItemViewHolder(view)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val currentItem = items[position]
        holder.textViewKeyword.text = "Keyword: " + currentItem.keyword
        holder.textViewDetail.text = "Detail: " + currentItem.detail
        holder.textViewId.text = "ID: " + currentItem.id

        Glide.with(holder.itemView.context)
            .load(currentItem.image)
            .diskCacheStrategy(DiskCacheStrategy.ALL)
            .into(holder.imageViewItem)
    }


}