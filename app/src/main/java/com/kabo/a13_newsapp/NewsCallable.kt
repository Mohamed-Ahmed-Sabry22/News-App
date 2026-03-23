package com.kabo.a13_newsapp

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsCallable {

    @GET("top-headlines")
    fun getData(
        @Query("country") country : String ="us",
        @Query("category") category : String = "general",
        @Query("apiKey") apiKey : String = "2000cf010b8c4e80878ec49641fe5a7d"
        ) : Call<NewsResponseModel>
}


//@Query("country") country: String = "us",