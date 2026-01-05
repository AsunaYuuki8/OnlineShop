package com.example.onlineshop.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.onlineshop.data.FirebaseDataSource
import com.example.onlineshop.data.Product
import com.example.onlineshop.ui.theme.OnlineShopTheme

class MainActivity : ComponentActivity() {

    private val dataSource = FirebaseDataSource()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            OnlineShopTheme {
                val context = LocalContext.current
                val products = remember { mutableStateListOf<Product>() }

                LaunchedEffect(Unit) {
                    dataSource.listenProducts(
                        onUpdate = { list ->
                            products.clear()
                            products.addAll(list)
                        },
                        onError = { error ->
                            Toast.makeText(context, "Error: ${error.message}", Toast.LENGTH_LONG).show()
                        }
                    )
                }

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ProductList(
                        items = products,
                        modifier = Modifier.padding(innerPadding),
                        onClick = { p ->
                            Toast.makeText(
                                context,
                                "Selected: ${p.name} — ₾${p.price}",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductList(
    items: List<Product>,
    modifier: Modifier = Modifier,
    onClick: (Product) -> Unit
) {
    LazyColumn(
        modifier = modifier.padding(16.dp),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        items(items) { product ->
            ProductItem(product = product, onClick = onClick)
        }
    }
}

@Composable
fun ProductItem(product: Product, onClick: (Product) -> Unit) {
    Text(
        text = "${product.name} — ₾${product.price}\n${product.description}",
        modifier = Modifier
            .padding(vertical = 8.dp)
            .clickable { onClick(product) }
    )
}
