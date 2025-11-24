package com.example.bai3_chplay

import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.MenuItem
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.updateLayoutParams
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.tabs.TabLayout

@Suppress("DEPRECATION")
class MainActivity : AppCompatActivity() {

    private lateinit var tabLayout: TabLayout
    private lateinit var rvNewArrivals: RecyclerView
    private lateinit var rvTopPicks: RecyclerView
    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tabLayout = findViewById(R.id.tabLayout)
        rvNewArrivals = findViewById(R.id.rvNewArrivals)
        rvTopPicks = findViewById(R.id.rvTopPicks)
        bottomNav = findViewById(R.id.bottomNav)

        setupTabs()
        setupNewArrivals()
        setupTopPicks()
        setupBottomNav()
    }

    private fun setupTabs() {
        val tabs = listOf("Apps", "Games", "Movies", "Books")
        for (t in tabs) tabLayout.addTab(tabLayout.newTab().setText(t))
    }

    private fun setupNewArrivals() {
        val data = (1..10).map { i ->
            Pair("Puzzle Adventure $i", "Puzzle · Casual · ${50 + i} MB")
        }

        rvNewArrivals.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)
        val totalHeight = dpToPx(300)
        val itemsPerScreen = 3
        val itemSpacing = dpToPx(10)
        val totalSpacing = itemSpacing * (itemsPerScreen - 1)
        val itemHeight = (totalHeight - totalSpacing) / itemsPerScreen
        val itemWidth = ViewGroup.LayoutParams.MATCH_PARENT

        rvNewArrivals.adapter = SuggestedAdapter(data, itemWidth, itemHeight, itemSpacing, isVertical = true)
        rvNewArrivals.setHasFixedSize(true)
        rvNewArrivals.updateLayoutParams { height = totalHeight }
    }

    private fun setupTopPicks() {
        val apps = (1..8).map { "App Pick $it" }
        rvTopPicks.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvTopPicks.adapter = RecommendedAdapter(apps)
        rvTopPicks.setHasFixedSize(true)
        rvTopPicks.updateLayoutParams { height = dpToPx(130) }
    }

    private fun setupBottomNav() {
        val menu = bottomNav.menu
        menu.clear()
        menu.add(0, R.id.nav_apps, 0, "Apps").setIcon(android.R.drawable.ic_menu_gallery)
        menu.add(0, R.id.nav_games, 1, "Games").setIcon(android.R.drawable.ic_menu_compass)
        menu.add(0, R.id.nav_search, 2, "Search").setIcon(android.R.drawable.ic_menu_search)
        menu.add(0, R.id.nav_movies, 3, "Movies").setIcon(android.R.drawable.ic_menu_slideshow)

        bottomNav.selectedItemId = R.id.nav_apps

        bottomNav.setOnNavigationItemSelectedListener { item: MenuItem ->
            when (item.itemId) {
                R.id.nav_apps -> true
                R.id.nav_games -> true
                R.id.nav_search -> true
                R.id.nav_movies -> true
                else -> false
            }
        }
    }

    inner class SuggestedAdapter(
        private val items: List<Pair<String, String>>,
        private val itemWidthPx: Int,
        private val itemHeightPx: Int,
        private val itemSpacingPx: Int,
        private val isVertical: Boolean = false
    ) : RecyclerView.Adapter<SuggestedAdapter.SuggestVH>() {

        inner class SuggestVH(val root: LinearLayout) : RecyclerView.ViewHolder(root) {
            val icon: ImageView = ImageView(root.context)
            val title: TextView = TextView(root.context)
            val subtitle: TextView = TextView(root.context)

            init {
                root.orientation = LinearLayout.HORIZONTAL
                root.setPadding(dpToPx(8), dpToPx(8), dpToPx(8), dpToPx(8))
                root.gravity = Gravity.CENTER_VERTICAL

                val iconLp = LinearLayout.LayoutParams(dpToPx(56), dpToPx(56))
                icon.layoutParams = iconLp
                icon.setBackgroundColor(Color.LTGRAY)
                icon.scaleType = ImageView.ScaleType.CENTER_CROP
                root.addView(icon)

                val texts = LinearLayout(root.context).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(dpToPx(8), 0, 0, 0)
                    layoutParams = LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                    )
                }
                title.setTextColor(Color.BLACK)
                title.textSize = 13f
                subtitle.setTextColor(Color.DKGRAY)
                subtitle.textSize = 12f
                texts.addView(title)
                texts.addView(subtitle)
                root.addView(texts)
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SuggestVH {
            val container = LinearLayout(parent.context)
            val lp = if (isVertical) {
                RecyclerView.LayoutParams(itemWidthPx, itemHeightPx)
            } else {
                RecyclerView.LayoutParams(itemWidthPx, ViewGroup.LayoutParams.MATCH_PARENT)
            }
            val half = itemSpacingPx / 2
            if (isVertical) lp.setMargins(0, half, 0, half) else lp.setMargins(half, dpToPx(6), half, dpToPx(6))
            container.layoutParams = lp
            container.setBackgroundColor(Color.WHITE)
            container.elevation = dpToPx(2).toFloat()
            return SuggestVH(container)
        }

        override fun onBindViewHolder(holder: SuggestVH, position: Int) {
            val (t, s) = items[position]
            holder.title.text = t
            holder.subtitle.text = s
        }

        override fun getItemCount(): Int = items.size
    }

    inner class RecommendedAdapter(private val items: List<String>) :
        RecyclerView.Adapter<RecommendedAdapter.RecVH>() {

        inner class RecVH(root: LinearLayout) : RecyclerView.ViewHolder(root) {
            val icon: ImageView = ImageView(root.context)
            val label: TextView = TextView(root.context)

            init {
                root.orientation = LinearLayout.VERTICAL
                root.gravity = Gravity.CENTER
                root.setPadding(dpToPx(8), dpToPx(8), dpToPx(8), dpToPx(8))

                val iconLp = LinearLayout.LayoutParams(dpToPx(72), dpToPx(72))
                icon.layoutParams = iconLp
                icon.setBackgroundColor(Color.LTGRAY)
                icon.scaleType = ImageView.ScaleType.CENTER_CROP
                root.addView(icon)

                label.textSize = 12f
                label.setTextColor(Color.BLACK)
                val lblLp = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
                lblLp.topMargin = dpToPx(6)
                root.addView(label, lblLp)
            }
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecVH {
            val root = LinearLayout(parent.context)
            val lp = RecyclerView.LayoutParams(dpToPx(100), ViewGroup.LayoutParams.WRAP_CONTENT)
            lp.setMargins(dpToPx(8), dpToPx(6), dpToPx(8), dpToPx(6))
            root.layoutParams = lp
            return RecVH(root)
        }

        override fun onBindViewHolder(holder: RecVH, position: Int) {
            holder.label.text = items[position]
        }

        override fun getItemCount(): Int = items.size
    }

    private fun dpToPx(dp: Int): Int =
        (dp * resources.displayMetrics.density + 0.5f).toInt()
}
