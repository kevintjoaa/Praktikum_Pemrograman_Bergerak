package com.example.modul_4

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "MainActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        showLogAndToast("onCreate")

        // 4️⃣ TAMBAH INTENT DI MainActivity.kt
        val btnNext = findViewById<Button>(R.id.btnNext)
        btnNext.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        val btnFinish = findViewById<Button>(R.id.btnFinish)
        btnFinish.setOnClickListener {
            finish()
        }
    }

    // 7️⃣ AKTIFKAN MENU DI MainActivity.kt
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_about -> {
                Toast.makeText(this, "Latihan Modul 4", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onStart() {
        super.onStart()
        showLogAndToast("onStart")
    }

    override fun onResume() {
        super.onResume()
        showLogAndToast("onResume")
    }

    override fun onPause() {
        super.onPause()
        showLogAndToast("onPause")
    }

    override fun onStop() {
        super.onStop()
        showLogAndToast("onStop")
    }

    override fun onRestart() {
        super.onRestart()
        showLogAndToast("onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        showLogAndToast("onDestroy")
    }

    private fun showLogAndToast(methodName: String) {
        Log.d(TAG, "$methodName called")
        Toast.makeText(this, "$methodName dipanggil", Toast.LENGTH_SHORT).show()
    }
}
