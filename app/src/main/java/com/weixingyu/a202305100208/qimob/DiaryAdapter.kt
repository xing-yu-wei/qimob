package com.weixingyu.a202305100208.qimob

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DiaryAdapter(private var diaryList: List<Diary> = emptyList()) :
    RecyclerView.Adapter<DiaryAdapter.DiaryViewHolder>() {

    // 点击日记时的回调函数（先不管，后面做详情页会用到）
    var onItemClick: ((Diary) -> Unit)? = null

    // 1. 创建格子
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DiaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_diary, parent, false)
        return DiaryViewHolder(view)
    }

    // 2. 往格子里填数据
    override fun onBindViewHolder(holder: DiaryViewHolder, position: Int) {
        val diary = diaryList[position]
        holder.tvTitle.text = diary.title
        holder.tvDate.text = diary.date

        // 根据数字显示心情图标
        holder.tvMood.text = when (diary.mood) {
            0 -> "😄"
            2 -> "😫"
            else -> "😐"
        }

        // 设置点击事件
        holder.itemView.setOnClickListener {
            onItemClick?.invoke(diary)
        }
    }

    // 3. 告诉列表有多少条数据
    override fun getItemCount(): Int = diaryList.size

    // 更新数据的方法
    fun updateData(newList: List<Diary>) {
        diaryList = newList
        notifyDataSetChanged()
    }

    // 这里的 ViewHolder 就像是用来暂存控件的容器
    class DiaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tv_item_title)
        val tvDate: TextView = itemView.findViewById(R.id.tv_item_date)
        val tvMood: TextView = itemView.findViewById(R.id.tv_item_mood)
    }
}