package com.kabo.a13_newsapp

import com.google.gson.annotations.SerializedName

data class NewsArticletModel(
    val title: String,
    val urlToImage: String,
    val url: String,
    val source: SourceModel
)