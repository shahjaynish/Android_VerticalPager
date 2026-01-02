package com.ext.verticalpager

import androidx.recyclerview.widget.RecyclerView

abstract class InfiniteVerticalPagerAdapter<VH : RecyclerView.ViewHolder>
    : RecyclerView.Adapter<VH>() {

    abstract fun getRealItemCount(): Int

    override fun getItemCount(): Int {
        return if (getRealItemCount() == 0) 0 else Int.MAX_VALUE
    }

    fun getRealPosition(position: Int): Int {
        return position % getRealItemCount()
    }
}
