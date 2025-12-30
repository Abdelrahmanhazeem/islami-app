package com.example.islami.home.tabs.hadith

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.islami.databinding.ItemHadithBinding
import com.example.islami.model.Hadith

class HadithCarouselAdapter(val hadithList: List<Hadith>) :
    RecyclerView.Adapter<HadithCarouselAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemBinding = ItemHadithBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(itemBinding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val hadith = hadithList[position]

        holder.viewBinding.title.text = hadith.title
        holder.viewBinding.content.text = hadith.content
    }

    override fun getItemCount(): Int {
        return hadithList.size
    }


    class ViewHolder(val viewBinding: ItemHadithBinding) : RecyclerView.ViewHolder(viewBinding.root)
}