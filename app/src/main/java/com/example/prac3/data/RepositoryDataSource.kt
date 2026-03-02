package com.example.prac3.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class RepositoryDataSource(private val context: Context) {

    fun loadReposFromAssets(): List<GithubRepo> {
        val json = context.assets.open("github_repos.json")
            .bufferedReader()
            .use { it.readText() }

        val gson = Gson()
        val type = object : TypeToken<List<GithubRepo>>() {}.type
        return gson.fromJson(json, type)
    }
}