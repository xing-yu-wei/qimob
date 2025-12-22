package com.weixingyu.a202305100208.qimob

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface DiaryDao {
    // 1. 插入一篇新日记
    @Insert
    fun insert(diary: Diary)

    // 2. 删除一篇日记
    @Delete
    fun delete(diary: Diary)

    // 3. 查询所有日记 (按 ID 倒序排列，最新的在最上面)
    @Query("SELECT * FROM diary ORDER BY id DESC")
    fun getAll(): List<Diary>

    // 4. 搜索日记 (查找标题或内容包含关键字的)
    @Query("SELECT * FROM diary WHERE title LIKE '%' || :keyword || '%' OR content LIKE '%' || :keyword || '%' ORDER BY id DESC")
    fun search(keyword: String): List<Diary>
}