package com.example.myshop

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewProducts)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Dữ liệu mẫu
        val products = listOf(
            Product(1, "Áo thun", R.drawable.ic_launcher_foreground, 150000.0, "Áo thun cotton cao cấp"),
            Product(2, "Quần jean", R.drawable.ic_launcher_foreground, 300000.0, "Quần jean xanh đậm"),
            Product(3, "Giày thể thao", R.drawable.ic_launcher_foreground, 500000.0, "Giày chạy bộ Nike")
        )

        // Setup adapter
        val adapter = ProductAdapter(products) { product ->
            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("PRODUCT_ID", product.id)
            intent.putExtra("PRODUCT_NAME", product.name)
            intent.putExtra("PRODUCT_PRICE", product.price)
            intent.putExtra("PRODUCT_IMAGE", product.image)
            intent.putExtra("PRODUCT_DESC", product.description)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
    }
}