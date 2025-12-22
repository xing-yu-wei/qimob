package com.weixingyu.a202305100208.qimob

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. 加载我们画好的布局 (activity_main.xml)
        setContentView(R.layout.activity_main)

        // 2. 找到右下角的悬浮按钮 (id 是我们在 xml 里写的 fab_add)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fab_add)

        // 3. 设置点击事件：点击后跳到写日记页面 (AddActivity)
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddActivity::class.java)
            startActivity(intent)
        }
    }
}