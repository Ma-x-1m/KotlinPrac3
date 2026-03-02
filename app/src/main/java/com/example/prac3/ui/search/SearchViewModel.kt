package com.example.prac3.ui.search

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.prac3.data.GithubRepo
import com.example.prac3.data.RepositoryDataSource
import com.example.prac3.domain.RepositorySearcher
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class SearchViewModel(
    private val dataSource: RepositoryDataSource,
    private val searcher: RepositorySearcher = RepositorySearcher()
) : ViewModel() {

    var query by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    var repos by mutableStateOf<List<GithubRepo>>(emptyList())
        private set

    private var allRepos by mutableStateOf<List<GithubRepo>>(emptyList())
    private var searchJob by mutableStateOf<Job?>(null)

    init {
        loadAllRepos()
    }

    private fun loadAllRepos() {
        viewModelScope.launch {
            allRepos = dataSource.loadReposFromAssets()
        }
    }

    fun onQueryChanged(newQuery: String) {
        query = newQuery
        debouncedSearch(newQuery)
    }

    private fun debouncedSearch(text: String) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            isLoading = true
            repos = searcher.searchRepos(text, allRepos)
            isLoading = false
        }
    }
}