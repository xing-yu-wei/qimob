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
    private lateinit var tvEmpty: TextView // 那个“还没写过日记”的提示文字

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. 初始化列表控件
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        tvEmpty = findViewById(R.id.tv_empty)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fab_add)

        // 2. 设置列表的布局方式 (垂直列表)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 3. 创建适配器并连接到列表
        adapter = DiaryAdapter()
        recyclerView.adapter = adapter

        // 4. 点击加号跳转
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddActivity::class.java)
            startActivity(intent)
        }
    }

    // ⭐️ 关键点：onResume 会在页面每次“可见”时调用
    // 所以当我们从“写日记”页面保存回来时，这里会自动执行，刷新列表！
    override fun onResume() {
        super.onResume()
        loadDiaries()
    }

    private fun loadDiaries() {
        // 1. 从数据库查出所有日记
        val diaryList = AppDatabase.getDatabase(this).diaryDao().getAll()

        // 2. 告诉适配器：有新数据了，快显示！
        adapter.updateData(diaryList)

        // 3. 控制“暂无数据”提示的显示与隐藏
        if (diaryList.isEmpty()) {
            tvEmpty.visibility = View.VISIBLE // 没数据，显示提示
        } else {
            tvEmpty.visibility = View.GONE    // 有数据，隐藏提示
        }
    }
}