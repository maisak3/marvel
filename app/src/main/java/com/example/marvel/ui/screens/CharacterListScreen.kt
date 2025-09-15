package com.example.marvel.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import com.example.marvel.ui.components.CharacterCard
import com.example.marvel.ui.components.ErrorItem
import com.example.marvel.ui.components.LoadingItem
import com.example.marvel.ui.viewmodels.CharacterListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(
    viewModel: CharacterListViewModel,
    onOpenDetails: (id: Int) -> Unit
) {
    val items = viewModel.characters.collectAsLazyPagingItems()
    var query by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        "MARVEL",
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black  // Changed from Red to Black
                ),
                actions = {
                    IconButton(onClick = { /* Handle search click */ }) {
                        Icon(
                            Icons.Default.Search, 
                            contentDescription = "Search",
                            tint = Color.Red  // Changed from White to Red
                        )
                    }
                }
            )
        }
    ) { padding ->
        
        LazyColumn(
            contentPadding = padding,
            verticalArrangement = Arrangement.spacedBy(0.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(items.itemCount) { index ->
                items[index]?.let { character ->
                    CharacterCard(character = character) {
                        onOpenDetails(character.id)
                    }
                }
            }
            
            // Handle loading states
            when (items.loadState.append) {
                is LoadState.Loading -> {
                    item { 
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
                is LoadState.Error -> {
                    item {
                        ErrorItem { items.retry() }
                    }
                }
                else -> {}
            }
        }
        
        // Handle initial loading
        if (items.loadState.refresh is LoadState.Loading && items.itemCount == 0) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }
        
        // Handle initial error
        if (items.loadState.refresh is LoadState.Error && items.itemCount == 0) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                ErrorItem { items.retry() }
            }
        }
    }
}
