package com.example.prac3.domain

import com.example.prac3.data.GithubRepo
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

class RepositorySearcher {

    suspend fun searchRepos(
        query: String,
        allRepos: List<GithubRepo>
    ): List<GithubRepo> {
        return withContext(Dispatchers.Default) {
            delay(300) // имитация сетевого запроса
            allRepos.filter { repo ->
                repo.full_name.contains(query, ignoreCase = true) ||
                        (repo.description?.contains(query, ignoreCase = true) ?: false)
            }
        }
    }
}