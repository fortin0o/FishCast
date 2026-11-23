package com.donald.fishcast.data.local

import android.content.Context
import com.donald.fishcast.domain.model.Fish
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

interface FishDataSource {
    fun getFishList(): List<Fish>
}

class FishJsonAssetDataSource(private val context: Context) : FishDataSource {

    override fun getFishList(): List<Fish> {
        return try {
            val jsonString = context.assets.open("fish_data.json")
                .bufferedReader()
                .use { it.readText() }

            val listType = object : TypeToken<List<Fish>>() {}.type
            Gson().fromJson(jsonString, listType) ?: emptyList()
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
