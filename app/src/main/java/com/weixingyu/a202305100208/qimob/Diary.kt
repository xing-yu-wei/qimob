package com.weixingyu.a202305100208.qimob

import androidx.room.Entity
import androidx.room.PrimaryKey

// @Entity 表示这就是一张“数据库表”，名字叫 "diary"
@Entity(tableName = "diary")
data class Diary(
    // @PrimaryKey 表示每一篇日记都有一个唯一的 ID，autoGenerate = true 表示 ID 自动增加，不用你管
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val title: String,      // 标题
    val content: String,    // 内容
    val date: String,       // 日期 (比如 "2023-12-22")
    val mood: Int           // 心情 (我们约定：0=开心, 1=平淡, 2=难过)
)