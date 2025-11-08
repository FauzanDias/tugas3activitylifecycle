package com.khairi.pmobtugas3

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.khairi.pmobtugas3.databinding.ActivityAddPostBinding
import com.khairi.pmobtugas3.model.Post


class AddPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPostBinding
    private var selectedImageUri: Uri? = null

    // Launcher untuk pilih gambar dari galeri
    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            selectedImageUri = it
            binding.ivPreview.setImageURI(it) // tampilkan gambar yang dipilih
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // === Tombol Pilih Gambar ===
        binding.btnPickImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        // === Tombol Simpan Postingan ===
        binding.btnSubmit.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val caption = binding.etCaption.text.toString().trim()
            val tanggal = binding.etTanggal.text.toString().trim()

            // 🔍 Cek apakah kolom kosong
            if (username.isEmpty() || caption.isEmpty() || tanggal.isEmpty() || selectedImageUri == null) {
                Toast.makeText(this, "Isi semua kolom dan pilih gambar!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ✅ Kalau semua terisi, buat post baru
            val post = Post(username, caption, tanggal, selectedImageUri.toString())
            val intent = Intent()
            intent.putExtra("post", post)
            setResult(Activity.RESULT_OK, intent)
            finish()
        }

    }
}