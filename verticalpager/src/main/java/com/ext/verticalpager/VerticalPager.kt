package com.ext.verticalpager

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.widget.FrameLayout
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.PagerSnapHelper
import androidx.recyclerview.widget.RecyclerView

class VerticalPager @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : FrameLayout(context, attrs) {

    private val recyclerView: RecyclerView
    private val layoutManager: LinearLayoutManager
    private val snapHelper = PagerSnapHelper()

    private var callback: VerticalPagerCallback? = null
    private var lastDy = 0
    private var startPosition = 0
    private var scaleEnabled = true
    private var alphaEnabled = true


    init {

        // 🔹 1. READ XML ATTRIBUTES
        context.theme.obtainStyledAttributes(
            attrs,
            R.styleable.VerticalPager,
            0, 0
        ).apply {
            try {
                startPosition =
                    getInt(R.styleable.VerticalPager_vp_startPosition, 0)
                scaleEnabled =
                    getBoolean(R.styleable.VerticalPager_vp_scaleEnabled, true)
                alphaEnabled =
                    getBoolean(R.styleable.VerticalPager_vp_alphaEnabled, true)
            } finally {
                recycle()
            }
        }

        // 🔹 2. RECYCLERVIEW SETUP
        recyclerView = RecyclerView(context)
        layoutManager = LinearLayoutManager(context, RecyclerView.VERTICAL, false)

        recyclerView.layoutManager = layoutManager
        recyclerView.overScrollMode = View.OVER_SCROLL_NEVER
        snapHelper.attachToRecyclerView(recyclerView)

        // 🔹 3. SCROLL + ANIMATION + CALLBACK
        recyclerView.addOnScrollListener(object : RecyclerView.OnScrollListener() {

            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                lastDy = dy

                if (!scaleEnabled && !alphaEnabled) return

                val center = rv.height / 2f

                for (i in 0 until rv.childCount) {
                    val child = rv.getChildAt(i)
                    val childCenter = (child.top + child.bottom) / 2f

                    val distance = kotlin.math.abs(center - childCenter)
                    val scale = 1 - (distance / rv.height) * 0.2f

                    if (scaleEnabled) {
                        child.scaleX = scale
                        child.scaleY = scale
                    }

                    if (alphaEnabled) {
                        child.alpha = scale
                    }
                }
            }

            override fun onScrollStateChanged(rv: RecyclerView, newState: Int) {
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {

                    val position =
                        layoutManager.findFirstCompletelyVisibleItemPosition()

                    if (position != RecyclerView.NO_POSITION) {
                        val direction =
                            if (lastDy > 0) SwipeDirection.UP else SwipeDirection.DOWN

                        callback?.onPageSelected(position, direction)
                    }
                }
            }
        })

        // 🔹 4. ADD VIEW TO LAYOUT
        addView(
            recyclerView,
            LayoutParams(
                LayoutParams.MATCH_PARENT,
                LayoutParams.MATCH_PARENT
            )
        )
    }


    fun setAdapter(adapter: RecyclerView.Adapter<*>) {
        recyclerView.adapter = adapter

        if (startPosition > 0) {
            recyclerView.scrollToPosition(startPosition)
        }
    }


    fun setInfiniteAdapter(adapter: InfiniteVerticalPagerAdapter<*>) {
        recyclerView.adapter = adapter

        val start = Int.MAX_VALUE / 2
        val offset = start - (start % adapter.getRealItemCount())
        recyclerView.scrollToPosition(offset)
    }

    fun setCurrentItem(position: Int, smooth: Boolean = true) {
        if (smooth)
            recyclerView.smoothScrollToPosition(position)
        else
            recyclerView.scrollToPosition(position)
    }

    fun setPagerCallback(callback: VerticalPagerCallback) {
        this.callback = callback
    }
}
