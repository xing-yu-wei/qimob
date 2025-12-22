package com.weixingyu.a202305100208.qimob

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SearchActivity : AppCompatActivity() {

    private lateinit var adapter: DiaryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        val etSearch = findViewById<EditText>(R.id.et_search)
        val btnDoSearch = findViewById<Button>(R.id.btn_do_search)
        val recyclerView = findViewById<RecyclerView>(R.id.rv_search_result)

        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = DiaryAdapter()
        recyclerView.adapter = adapter

        // 点击搜索结果跳到详情页
        adapter.onItemClick = { diary ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("id", diary.id)
            intent.putExtra("title", diary.title)
            intent.putExtra("content", diary.content)
            intent.putExtra("date", diary.date)
            intent.putExtra("mood", diary.mood)
            startActivity(intent)
        }

        // 👇 只有点了按钮，才去查数据库
        btnDoSearch.setOnClickListener {
            val keyword = etSearch.text.toString().trim()
            searchDiaries(keyword)
        }

        // 刚进来的时候显示全部
        searchDiaries("")
    }

    private fun searchDiaries(keyword: String) {
        val dao = AppDatabase.getDatabase(this).diaryDao()
        val list = if (keyword.isEmpty()) {
            dao.getAll()
        } else {
            dao.search(keyword)
        }
        adapter.updateData(list)
    }
}