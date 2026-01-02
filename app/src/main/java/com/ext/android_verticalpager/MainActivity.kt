package com.ext.android_verticalpager

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.ext.verticalpager.SwipeDirection
import com.ext.verticalpager.VerticalPager
import com.ext.verticalpager.VerticalPagerCallback

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val verticalPager = findViewById<VerticalPager>(R.id.verticalPager)

        val data = listOf(
            "Page 1",
            "Page 2",
            "Page 3",
            "Page 4",
            "Page 5"
        )

        val adapter = MainPagerAdapter(data)
        verticalPager.setInfiniteAdapter(adapter)

        verticalPager.setPagerCallback(object : VerticalPagerCallback {
            override fun onPageSelected(
                position: Int,
                direction: SwipeDirection
            ) {
                Log.d(
                    "VerticalPager",
                    "Page = $position, Direction = $direction"
                )
            }
        })
    }
}