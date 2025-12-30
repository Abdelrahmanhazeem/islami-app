package com.example.islami.home.tabs.quran

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.islami.databinding.ItemChapterBinding
import com.example.islami.model.Chapter

class ChaptersAdapter(val chapters: List<Chapter>) :
    RecyclerView.Adapter<ChaptersAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemBinding = ItemChapterBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(itemBinding)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val chapter = chapters[position]

        holder.itemBinding.tvEnglishTitle.text = chapter.titleEn
        holder.itemBinding.tvArabicTitle.text = chapter.titleAr
        holder.itemBinding.tvVerseNumber.text = chapter.versesNumber
        holder.itemBinding.tvChapterIndex.text = "${chapter.index + 1}"

    }

    override fun getItemCount(): Int {
        return chapters.size
    }

    class ViewHolder(val itemBinding: ItemChapterBinding) :
        RecyclerView.ViewHolder(itemBinding.root) {

    }
}