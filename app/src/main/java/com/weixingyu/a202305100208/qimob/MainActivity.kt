package com.weixingyu.a202305100208.qimob

import android.content.Intent
import android.os.Bundle
import android.view.View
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

        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = DiaryAdapter()
        recyclerView.adapter = adapter

        // 👇👇👇 新增：点击列表项的跳转逻辑 👇👇👇
        adapter.onItemClick = { diary ->
            val intent = Intent(this, DetailActivity::class.java)
            // 把这篇日记的所有信息都传过去
            intent.putExtra("id", diary.id)
            intent.putExtra("title", diary.title)
            intent.putExtra("content", diary.content)
            intent.putExtra("date", diary.date)
            intent.putExtra("mood", diary.mood)
            startActivity(intent)
        }
        // 👆👆👆 新增结束 👆👆👆

        fabAdd.setOnClickListener {
            val intent = Intent(this, AddActivity::class.java)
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