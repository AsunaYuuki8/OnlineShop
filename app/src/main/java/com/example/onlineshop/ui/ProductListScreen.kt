package com.example.onlineshop.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.onlineshop.data.FirebaseDataSource
import com.example.onlineshop.data.Product

@Composable
fun ProductListScreen() {
    val context = LocalContext.current
    var products by remember { mutableStateOf(listOf<Product>()) }

    LaunchedEffect(Unit) {
        FirebaseDataSource.listenProducts { updatedList ->
            products = updatedList
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("პროდუქტები") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            items(products) { product ->
                ProductItem(product = product) {
                    Toast.makeText(
                        context,
                        "${product.name} — ₾${product.price}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
