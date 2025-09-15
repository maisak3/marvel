////package com.example.marvel.ui.components
////
////import androidx.compose.foundation.layout.*
////import androidx.compose.material3.*
////import androidx.compose.runtime.Composable
////import androidx.compose.ui.Alignment
////import androidx.compose.ui.Modifier
////import androidx.compose.ui.unit.dp
////
////@Composable
////fun LoadingItem(modifier: Modifier = Modifier) {
////    Box(
////        modifier = modifier
////            .fillMaxWidth()
////            .padding(16.dp),
////        contentAlignment = Alignment.Center
////    ) {
////        CircularProgressIndicator()
////    }
////}
//
//package com.example.marvel.ui.components
//
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.*
//import androidx.compose.runtime.Composable
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.unit.dp
//
//@Composable
//fun LoadingItem() {
//    Box(Modifier.fillMaxWidth().height(72.dp), contentAlignment = Alignment.Center) {
//        CircularProgressIndicator()
//    }
//}
//
//@Composable
//fun ErrorItem(onRetry: () -> Unit) {
//    Row(
//        Modifier.fillMaxWidth().padding(16.dp),
//        horizontalArrangement = Arrangement.SpaceBetween,
//        verticalAlignment = Alignment.CenterVertically
//    ) {
//        Text("Something went wrong.")
//        TextButton(onClick = onRetry) { Text("Retry") }
//    }
//}
