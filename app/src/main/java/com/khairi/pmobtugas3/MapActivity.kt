package com.khairi.pmobtugas3

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.khairi.pmobtugas3.databinding.ActivityMapBinding

private lateinit var binding: ActivityMapBinding

class MapActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMapBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnMap.setOnClickListener {
                binding.btnMap.setOnClickListener {
                    val intent = Intent(this@MapActivity, MainActivity::class.java)
                    startActivity(intent)
                }
            }
        }
    }
}