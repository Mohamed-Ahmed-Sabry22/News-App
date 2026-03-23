package com.kabo.a13_newsapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.kabo.a13_newsapp.databinding.ActivityMainBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        LoadNews()

        binding.swipeRefresh.setOnRefreshListener {
            LoadNews()
        }

    }

    private fun LoadNews() {
        val retrofit = Retrofit
            .Builder()
            .baseUrl("https://newsapi.org/v2/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val callable = retrofit.create(NewsCallable::class.java)
        callable.getData().enqueue(object : Callback<NewsResponseModel> {
            override fun onResponse(
                call: Call<NewsResponseModel?>,
                response: Response<NewsResponseModel?>
            ) {
                val news = response.body()
                val articlesList = news?.articles!!
                showNews(articlesList)
                binding.progress.isVisible = false
                binding.swipeRefresh.isRefreshing = false
            }

            override fun onFailure(call: Call<NewsResponseModel?>, t: Throwable) {
                Log.d("trace", "Error: ${t?.message}")
                binding.progress.isVisible = false
                binding.swipeRefresh.isRefreshing = false
            }
        })
    }

    private fun showNews(articles : ArrayList<NewsArticletModel>){
        val adapter = ArticleAdapter(this , articles)
        binding.newsList.adapter = adapter
    }
}

// https://newsapi.org/v2


//https://newsapi.org/v2/top-headlines?country=us&category=general&apiKey=2000cf010b8c4e80878ec49641fe5a7d