package com.weixingyu.a202305100208.qimob

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// 声明数据库包含哪张表 (Diary)，版本号是 1
@Database(entities = [Diary::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    // 获取操作接口
    abstract fun diaryDao(): DiaryDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        // 获取数据库实例的固定写法 (单例模式)
        // 答辩如果问“为什么这么写”，就说“为了保证整个 App 只有一个数据库连接，节省内存”。
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mood_diary_database" // 数据库文件的名字
                )
                    // 允许在主线程操作数据库 (为了简单起见，且数据量小，这样写不会卡顿)
                    .allowMainThreadQueries()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}