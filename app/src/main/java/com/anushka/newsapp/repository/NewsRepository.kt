package com.anushka.newsapp.repository

import com.anushka.newsapp.data.local.ArticleDatabase
import com.anushka.newsapp.data.model.Article
import com.anushka.newsapp.data.remote.RetrofitInstance

class NewsRepository(private val db: ArticleDatabase) {

    suspend fun getHeadlines(countryCode: String, pageNumber: Int) =
        RetrofitInstance.api.getHeadlines(countryCode, pageNumber)

    suspend fun searchNews(searchQuery: String, pageNumber: Int) =
        RetrofitInstance.api.searchNews(searchQuery, pageNumber)

    suspend fun saveArticle(article: Article) =
        db.getArticleDao().insertArticle(article)

    suspend fun deleteArticle(article: Article) =
        db.getArticleDao().deleteArticle(article)

    fun getSavedArticles() =
        db.getArticleDao().getSavedArticles()
}