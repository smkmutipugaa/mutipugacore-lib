package com.mutipuga.core

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.viewbinding.ViewBinding
import com.bumptech.glide.Glide
import com.mutipuga.core.network.ApiService
import com.mutipuga.core.utils.Constants.BASE_URL
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.text.NumberFormat
import java.util.*

object AppHelper {

    // --- 1. NETWORKING ---
    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }

    // --- 2. CRUD HELPER ---
    suspend fun <T> execute(
        call: suspend () -> Response<T>,
        onLoading: (Boolean) -> Unit,
        onSuccess: (T?) -> Unit,
        onError: (String) -> Unit
    ) {
        onLoading(true)
        try {
            val res = call()
            if (res.isSuccessful) onSuccess(res.body())
            else onError("Gagal: ${res.message()}")
        } catch (e: Exception) {
            onError("Koneksi Bermasalah")
        } finally {
            onLoading(false)
        }
    }

    // --- 3. UI & IMAGE HELPER ---
    fun Context.showToast(msg: String?) {
        msg?.let { Toast.makeText(this, it, Toast.LENGTH_SHORT).show() }
    }

    fun ImageView.load(url: String?) {
        Glide.with(this.context).load(url).into(this)
    }

    var View.visible: Boolean
        get() = isVisible
        set(value) { isVisible = value }

    // --- 4. NAVIGATION ---
    inline fun <reified T : Activity> Context.move() {
        startActivity(Intent(this, T::class.java))
    }

    inline fun <reified T : Activity> Context.moveClear() {
        val intent = Intent(this, T::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
    }

    // --- 5. FORMATTER ---
    fun Int?.toRupiah(): String {
        val localeID = Locale("id", "ID")
        return NumberFormat.getCurrencyInstance(localeID).format(this ?: 0)
            .replace(",00", "").replace("Rp", "Rp ")
    }

    // --- 6. VIEW BINDING HELPER ---
    inline fun <T : ViewBinding> AppCompatActivity.inflate(
        crossinline bindingInflater: (LayoutInflater) -> T
    ) = lazy(LazyThreadSafetyMode.NONE) { bindingInflater.invoke(layoutInflater) }

    // --- 7. VIEWMODEL HELPER ---
    inline fun <reified T : ViewModel> AppCompatActivity.viewModels() =
        lazy { ViewModelProvider(this)[T::class.java] }

    // --- 8. SESSION ---
    class Pref(context: Context) {
        private val p = context.getSharedPreferences("MUTIPUGA_PREF", Context.MODE_PRIVATE)
        fun save(key: String, value: Any) {
            val e = p.edit()
            when (value) {
                is String -> e.putString(key, value)
                is Int -> e.putInt(key, value)
                is Boolean -> e.putBoolean(key, value)
            }
            e.apply()
        }
        fun getString(key: String) = p.getString(key, "") ?: ""
        fun getBool(key: String) = p.getBoolean(key, false)
        fun clear() = p.edit().clear().apply()
    }
}