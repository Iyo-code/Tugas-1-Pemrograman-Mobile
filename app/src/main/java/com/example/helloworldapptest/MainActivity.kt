package com.example.helloworldapptest

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout

class MainActivity : AppCompatActivity() {

    private lateinit var btnTampilkan: Button
    private lateinit var cardIdentitas: LinearLayout
    private var isShowing = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnTampilkan = findViewById(R.id.btnTampilkan)
        cardIdentitas = findViewById(R.id.cardIdentitas)

        btnTampilkan.setOnClickListener {
            if (!isShowing) {
                cardIdentitas.visibility = View.VISIBLE
                btnTampilkan.text = "SEMBUNYIKAN"
                isShowing = true
            } else {
                cardIdentitas.visibility = View.GONE
                btnTampilkan.text = "TAMPILKAN IDENTITAS"
                isShowing = false
            }
        }
    }
}