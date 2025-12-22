package com.weixingyu.a202305100208.qimob

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var adapter: DiaryAdapter
    private lateinit var tvEmpty: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        tvEmpty = findViewById(R.id.tv_empty)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fab_add)
        // 1. 找到搜索按钮
        val btnSearch = findViewById<ImageView>(R.id.btn_to_search)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = DiaryAdapter()
        recyclerView.adapter = adapter

        // 点击列表项 -> 详情页
        adapter.onItemClick = { diary ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("id", diary.id)
            intent.putExtra("title", diary.title)
            intent.putExtra("content", diary.content)
            intent.putExtra("date", diary.date)
            intent.putExtra("mood", diary.mood)
            startActivity(intent)
        }

        // 点击加号 -> 添加页
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddActivity::class.java)
            startActivity(intent)
        }

        // 2. 👇 点击搜索图标 -> 跳转到搜索页
        btnSearch.setOnClickListener {
            val intent = Intent(this, SearchActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        loadDiaries()
    }

    private fun loadDiaries() {
        val diaryList = AppDatabase.getDatabase(this).diaryDao().getAll()
        adapter.updateData(diaryList)
        if (diaryList.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE
        } else {
            tvEmpty.visibility = View.GONE
        }
    }
}