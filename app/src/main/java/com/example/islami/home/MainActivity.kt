package com.example.islami.home

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.islami.R
import com.example.islami.databinding.ActivityMainBinding
import com.example.islami.home.tabs.RadioFragment
import com.example.islami.home.tabs.TasbehFragment
import com.example.islami.home.tabs.hadith.HadithFragment
import com.example.islami.home.tabs.quran.QuranFragment

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.bvNavigationBar.setOnItemSelectedListener { menuItem ->

            val fragment: Fragment = when (menuItem.itemId) {
                R.id.navigation_quran -> {
                    QuranFragment()
                }

                R.id.navigation_hadith -> {
                    HadithFragment()
                }

                R.id.navigation_sibha -> {
                    TasbehFragment()
                }

                R.id.navigation_radio -> {
                    RadioFragment()
                }

                else -> {
                    QuranFragment()
                }
            }

            showFragment(fragment)
            return@setOnItemSelectedListener true
        }
        binding.bvNavigationBar.selectedItemId = R.id.navigation_quran
    }

    fun showFragment(fragment: Fragment) {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}