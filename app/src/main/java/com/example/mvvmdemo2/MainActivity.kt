package com.example.mvvmdemo2

import android.os.Bundle
import androidx.activity.R
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.ViewModelProvider
import com.example.mvvmdemo.MainViewModel
import com.example.mvvmdemo.MainViewModelFactory
import com.example.mvvmdemo.Quote
import com.example.mvvmdemo.QuoteDatabase
import com.example.mvvmdemo.QuoteRepository

import com.example.mvvmdemo2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var binding: ActivityMainBinding
    lateinit var mainViewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = DataBindingUtil.setContentView(this, com.example.mvvmdemo2.R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        val dao = QuoteDatabase.getDatabase(applicationContext).quoteDao()
        val repository = QuoteRepository(dao)
        mainViewModel =
            ViewModelProvider(this, MainViewModelFactory(repository))
                .get(MainViewModel::class.java)

        mainViewModel.getQuotes().observe(this,  {
            binding.quotes = it.toString()
        })

        binding.btnAddQuote.setOnClickListener {

            val quote = Quote(0, "this is the added quote", "rohan")
            mainViewModel.insertQuote(quote)

        }


    }
}