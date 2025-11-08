package com.khairi.pmobtugas3

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.khairi.pmobtugas3.databinding.ActivityEditPostBinding
import com.khairi.pmobtugas3.model.Post

class EditPostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditPostBinding
    private var selectedImageUri: Uri? = null

    private val pickImageLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                selectedImageUri = it
                binding.ivPreview.setImageURI(it)
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditPostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val post = intent.getParcelableExtra<Post>("post")
        val position = intent.getIntExtra("position", -1)

        post?.let {
            binding.etUsername.setText(it.username)
            binding.etCaption.setText(it.caption)
            binding.etTanggal.setText(it.tanggal)
            if (post == null) {
                binding.etUsername.setText("")
                binding.etCaption.setText("")
                binding.etTanggal.setText("")
            }
        }

        binding.btnPickImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.btnSave.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val caption = binding.etCaption.text.toString()
            val tanggal = binding.etTanggal.text.toString()
            val updated = Post(username, caption, tanggal, selectedImageUri?.toString() ?: post?.imageUri)

            val intent = Intent()
            intent.putExtra("post", updated)
            intent.putExtra("position", position)
            setResult(Activity.RESULT_OK, intent)
            finish()
        }
    }
}