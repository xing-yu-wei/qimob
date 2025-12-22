package com.weixingyu.a202305100208.qimob

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // 1. 设置返回按钮
        val toolbar = findViewById<Toolbar>(R.id.toolbar_detail)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        // 2. 找到控件
        val tvTitle = findViewById<TextView>(R.id.tv_detail_title)
        val tvDate = findViewById<TextView>(R.id.tv_detail_date)
        val tvMood = findViewById<TextView>(R.id.tv_detail_mood)
        val tvContent = findViewById<TextView>(R.id.tv_detail_content)
        val btnDelete = findViewById<Button>(R.id.btn_delete)

        // 3. 接收主页传过来的数据 (Intent)
        val id = intent.getLongExtra("id", -1)
        val title = intent.getStringExtra("title")
        val content = intent.getStringExtra("content")
        val date = intent.getStringExtra("date")
        val mood = intent.getIntExtra("mood", 1)

        // 4. 显示到屏幕上
        tvTitle.text = title
        tvContent.text = content
        tvDate.text = date
        tvMood.text = when (mood) {
            0 -> "😄 开心"
            2 -> "😫 难过"
            else -> "😐 平淡"
        }

        // 5. 删除按钮逻辑
        btnDelete.setOnClickListener {
            // 先构造一个临时的日记对象，只需要 id 对就行
            if (id != -1L) {
                val diaryToDelete = Diary(id = id, title = "", content = "", date = "", mood = 0)

                // 调用数据库删除
                AppDatabase.getDatabase(this).diaryDao().delete(diaryToDelete)

                Toast.makeText(this, "删除成功", Toast.LENGTH_SHORT).show()
                finish() // 关闭页面，回到主页
            }
        }
    }
}