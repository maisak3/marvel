package com.example.marvel.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import com.example.marvel.ui.viewmodels.CharacterDetailViewModel
import com.example.marvel.ui.viewmodels.ResourceItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDetailScreen(
    viewModel: CharacterDetailViewModel,
    id: Int,
    onNavigateBack: () -> Unit = {}
) {
    LaunchedEffect(id) {
        viewModel.loadCharacter(id)
    }
    val ui by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(ui.name) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        containerColor = Color(0xFFF5F5F5) // Light grey background
    ) { padding ->
        if (ui.loading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else if (ui.error != null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Error: ${ui.error}")
            }
        } else {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header Image
                AsyncImage(
                    model = ui.headerImage,
                    contentDescription = ui.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(240.dp),
                    contentScale = ContentScale.Crop
                )
                
                // Character Info Section
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "NAME",
                        style = MaterialTheme.typography.labelMedium,
                        color = Color.Red,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = ui.name,
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    
                    if (ui.description.isNotBlank()) {
                        Text(
                            text = "DESCRIPTION",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.Red,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = ui.description,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                    }
                }

                // Resource Sections with Lazy Loading
                ResourceHorizontalSection(
                    title = "COMICS", 
                    items = ui.comics,
                    onItemClick = { index -> viewModel.openModal(ui.comics, index) },
                    onLoadImage = { resourceURI -> viewModel.loadImageForItem(resourceURI, "comics") }
                )
                ResourceHorizontalSection(
                    title = "SERIES", 
                    items = ui.series,
                    onItemClick = { index -> viewModel.openModal(ui.series, index) },
                    onLoadImage = { resourceURI -> viewModel.loadImageForItem(resourceURI, "series") }
                )
                ResourceHorizontalSection(
                    title = "STORIES", 
                    items = ui.stories,
                    onItemClick = { index -> viewModel.openModal(ui.stories, index) },
                    onLoadImage = { resourceURI -> viewModel.loadImageForItem(resourceURI, "stories") }
                )
                ResourceHorizontalSection(
                    title = "EVENTS", 
                    items = ui.events,
                    onItemClick = { index -> viewModel.openModal(ui.events, index) },
                    onLoadImage = { resourceURI -> viewModel.loadImageForItem(resourceURI, "events") }
                )

                // Related Links
                if (ui.links.isNotEmpty()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "RELATED LINKS",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.Red,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )
                        ui.links.forEach { link ->
                            ListItem(
                                headlineContent = { 
                                    Text(link.type.replaceFirstChar(Char::titlecase)) 
                                },
                                trailingContent = {
                                    Icon(
                                        imageVector = Icons.Default.ArrowForward,
                                        contentDescription = null
                                    )
                                },
                                modifier = Modifier.clickable { 
                                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse(link.url))
                                    context.startActivity(intent)
                                }
                            )
                            HorizontalDivider()
                        }
                    }
                }
            }
        }
    }

    // Fullscreen Modal with Pagination
    if (ui.modalState.isVisible) {
        ImageModal(
            items = ui.modalState.items,
            currentIndex = ui.modalState.currentIndex,
            onClose = { viewModel.closeModal() },
            onNext = { viewModel.nextItem() },
            onPrevious = { viewModel.previousItem() }
        )
    }
}

@Composable
private fun ResourceHorizontalSection(
    title: String,
    items: List<ResourceItem>,
    onItemClick: (Int) -> Unit,
    onLoadImage: (String) -> Unit
) {
    if (items.isEmpty()) return
    
    Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelMedium,
            color = Color.Red,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 4.dp)
        ) {
            itemsIndexed(items) { index, item ->
                ResourceCard(
                    item = item,
                    onClick = { onItemClick(index) },
                    onLoadImage = { onLoadImage(item.resourceURI) }
                )
            }
        }
    }
}

@Composable
private fun ResourceCard(
    item: ResourceItem,
    onClick: () -> Unit,
    onLoadImage: () -> Unit
) {
    // Trigger image loading when card becomes visible
    LaunchedEffect(item.resourceURI) {
        if (item.imageUrl == null && !item.isImageLoading) {
            onLoadImage()
        }
    }

    Column(
        modifier = Modifier
            .width(120.dp)
            .clickable { onClick() }
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color.Gray.copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center
        ) {
            if (item.imageUrl != null) {
                AsyncImage(
                    model = item.imageUrl,
                    contentDescription = item.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else if (item.isImageLoading) {
                CircularProgressIndicator(modifier = Modifier.size(24.dp))
            } else {
                // Placeholder or default image
                Text(
                    text = "No Image",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }
        }
        Text(
            text = item.name,
            style = MaterialTheme.typography.bodySmall,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(top = 4.dp)
                .fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun ImageModal(
    items: List<ResourceItem>,
    currentIndex: Int,
    onClose: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit
) {
    Dialog(
        onDismissRequest = onClose,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .pointerInput(Unit) {
                    detectHorizontalDragGestures { _, dragAmount ->
                        if (dragAmount > 50) {
                            onPrevious()
                        } else if (dragAmount < -50) {
                            onNext()
                        }
                    }
                }
        ) {
            // Current Item
            if (items.isNotEmpty() && currentIndex < items.size) {
                val currentItem = items[currentIndex]
                
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    AsyncImage(
                        model = currentItem.imageUrl,
                        contentDescription = currentItem.name,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(bottom = 16.dp),
                        contentScale = ContentScale.Fit
                    )
                    
                    Text(
                        text = currentItem.name,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    
                    // Pagination
                    Text(
                        text = "${currentIndex + 1}/${items.size}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.7f)
                    )
                }
            }
            
            // Close Button
            IconButton(
                onClick = onClose,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(16.dp)
            ) {
                Icon(
                    Icons.Default.Close,
                    contentDescription = "Close",
                    tint = Color.White
                )
            }
        }
    }
}
