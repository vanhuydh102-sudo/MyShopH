package com.example.myshop

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // Nhận dữ liệu từ Intent
        val productName = intent.getStringExtra("PRODUCT_NAME")
        val productPrice = intent.getDoubleExtra("PRODUCT_PRICE", 0.0)
        val productImage = intent.getIntExtra("PRODUCT_IMAGE", 0)
        val productDesc = intent.getStringExtra("PRODUCT_DESC")

        // Hiển thị dữ liệu
        findViewById<ImageView>(R.id.imgProductDetail).setImageResource(productImage)
        findViewById<TextView>(R.id.tvProductNameDetail).text = productName
        findViewById<TextView>(R.id.tvProductPriceDetail).text = "$productPrice VNĐ"
        findViewById<TextView>(R.id.tvProductDescription).text = productDesc
    }
}