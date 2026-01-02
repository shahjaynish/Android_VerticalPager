package com.ext.android_verticalpager

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ext.verticalpager.InfiniteVerticalPagerAdapter

class MainPagerAdapter(
    private val items: List<String>
) : InfiniteVerticalPagerAdapter<MainPagerAdapter.PageVH>() {

    inner class PageVH(view: View) : RecyclerView.ViewHolder(view) {
        private val text: TextView = view.findViewById(R.id.txtPage)

        fun bind(data: String) {
            text.text = data
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PageVH {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_page, parent, false)
        return PageVH(view)
    }

    override fun onBindViewHolder(holder: PageVH, position: Int) {
        val realPos = getRealPosition(position)
        holder.bind(items[realPos])
    }

    override fun getRealItemCount(): Int = items.size
}
