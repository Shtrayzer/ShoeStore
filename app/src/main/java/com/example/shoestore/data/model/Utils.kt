package com.example.shoestore.data.model
import android.content.Context
import android.graphics.Bitmap
import java.io.ByteArrayOutputStream

fun Bitmap.toBytes(context: Context): ByteArray {
    val outputStream = ByteArrayOutputStream()
    this.compress(Bitmap.CompressFormat.JPEG, 80, outputStream)
    return outputStream.toByteArray()
}

fun getPublicImageUrl(fileName: String): String {
    return "https://hgpmkdoyhscaubrwsjpg.supabase.co/storage/v1/object/public/avatars/$fileName"
}