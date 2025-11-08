package com.khairi.pmobtugas3.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import com.khairi.pmobtugas3.R

@Parcelize
data class Post(
    val username: String,
    val caption: String,
    val tanggal: String,
    val imageUri: String?,
    val profileResId: Int = R.drawable.ic_person
) : Parcelable
