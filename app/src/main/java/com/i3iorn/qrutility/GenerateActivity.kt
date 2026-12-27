package com.i3iorn.qrutility

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.i3iorn.qrutility.databinding.ActivityGenerateBinding

class GenerateActivity : AppCompatActivity() {

    private lateinit var binding: ActivityGenerateBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGenerateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = getString(R.string.action_generate)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        binding.generateButton.setOnClickListener {
            val url = binding.urlInput.text.toString().trim()
            if (url.isEmpty()) {
                binding.urlInput.error = getString(R.string.error_enter_url)
                return@setOnClickListener
            }
            try {
                val bitmap = QrEncoder.encode(url, 512, 512)
                binding.qrImage.setImageBitmap(bitmap)
                binding.qrImage.visibility = View.VISIBLE
            } catch (e: Exception) {
                Toast.makeText(this, getString(R.string.error_generate), Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
