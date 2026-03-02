package com.example.prac3.ui.search

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prac3.data.GithubRepo
import com.example.prac3.data.RepositoryDataSource


@Composable
fun SearchScreen() {
    val context = LocalContext.current
    val dataSource = remember { RepositoryDataSource(context) }
    val factory = remember(dataSource) { SearchViewModelFactory(dataSource) }

    // ✅ ЯВНО указываем тип ViewModel
    val viewModel: SearchViewModel = viewModel(
        factory = factory
    )

    SearchContent(viewModel = viewModel)
}

@Composable
private fun SearchContent(viewModel: SearchViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp, 50.dp)
    ) {
        OutlinedTextField(
            value = viewModel.query,
            onValueChange = viewModel::onQueryChanged,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Search repositories") }
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (viewModel.isLoading) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(viewModel.repos) { repo ->
                RepoItem(repo)
            }
        }
    }
}

@Composable
fun RepoItem(repo: GithubRepo) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = repo.full_name,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = repo.description ?: "No description")
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "⭐ ${repo.stargazers_count}  |  ${repo.language ?: "Unknown"}"
            )
        }
    }
}