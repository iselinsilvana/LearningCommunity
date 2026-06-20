package com.iselinsilvana.learningcommunity.data.local

import androidx.room.TypeConverter

class Converters {
    @TypeConverter
    fun fromListOfStrings(list: List<String>?): String? {
        return list?.joinToString(",")
    }

    @TypeConverter
    fun toListOfStrings(value: String?): List<String>? {
        return value?.split(",")?.map { it.trim() }
    }
}