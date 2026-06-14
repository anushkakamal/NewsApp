package com.anushka.newsapp.data.local

import androidx.room.TypeConverter
import com.anushka.newsapp.data.model.Source

class Converters {
    @TypeConverter
    fun fromSource(source: Source?): String? {
        return source?.name
    }

    @TypeConverter
    fun toSource(name: String?): Source? {
        return name?.let { Source(null, it) }
    }
}