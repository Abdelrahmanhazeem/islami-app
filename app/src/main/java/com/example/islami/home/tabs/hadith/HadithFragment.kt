package com.example.islami.home.tabs.hadith

import android.os.Bundle
import android.util.TypedValue
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.islami.databinding.FragmentHadithBinding
import com.example.islami.model.Hadith
import com.google.android.material.carousel.CarouselLayoutManager
import com.google.android.material.carousel.CarouselSnapHelper
import com.google.android.material.carousel.FullScreenCarouselStrategy
import kotlin.math.roundToInt

class HadithFragment : Fragment() {

    lateinit var viewBinding: FragmentHadithBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        viewBinding = FragmentHadithBinding.inflate(inflater, container, false)
        return viewBinding.root
    }


    val hadithList: MutableList<Hadith> = mutableListOf()

    lateinit var adapter: HadithCarouselAdapter
    lateinit var layoutManager: CarouselLayoutManager

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        readAhadithfile()
        initHadithRecycler()
    }

    private fun initHadithRecycler() {
        adapter = HadithCarouselAdapter(hadithList)
        layoutManager = CarouselLayoutManager(
            FullScreenCarouselStrategy(),
            CarouselLayoutManager.HORIZONTAL
        )
        layoutManager.carouselAlignment = CarouselLayoutManager.ALIGNMENT_CENTER
        viewBinding.rvHadith.adapter = adapter
        viewBinding.rvHadith.layoutManager = layoutManager

        val snapHelper = CarouselSnapHelper()
        snapHelper.attachToRecyclerView(viewBinding.rvHadith)

        viewBinding.rvHadith.addItemDecoration(
            MarginItemDecoration(getMarginInPx())
        )
    }

    fun readAhadithfile() {
        val fileContent = activity?.assets?.open("hadith/ahadeth.txt")
            ?.bufferedReader().use { it?.readText() }
        if (fileContent == null) return

        val hadithLinesList = fileContent.trim().split("#")
        hadithLinesList.forEach { singleHadith ->
            val lines = singleHadith.trim().split("\n")
            val title = lines[0]
            val content = lines.takeLast(lines.size - 1).joinToString("\n")

            val hadith = Hadith(title, content)
            hadithList.add(hadith)
        }
    }

    fun getMarginInPx(): Int {
        val r = resources
        val px = TypedValue.applyDimension(
            TypedValue.COMPLEX_UNIT_DIP, 24f, r.displayMetrics
        ).roundToInt()
        return px
    }
}