package com.anushka.newsapp.data.local

import androidx.lifecycle.LiveData
import androidx.room.*
import com.anushka.newsapp.data.model.Article

@Dao
interface ArticleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticle(article: Article)

    @Delete
    suspend fun deleteArticle(article: Article)

    @Query("SELECT * FROM articles")
    fun getSavedArticles(): LiveData<List<Article>>
}