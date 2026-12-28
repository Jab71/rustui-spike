package com.example.rustui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.example.rustui.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    /** Реализация на Rust: rust/src/lib.rs, Java_com_example_rustui_MainActivity_nativeEcho. */
    private external fun nativeEcho(input: String): String?

    override fun onCreate(savedInstanceState: Bundle?) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnEcho.setOnClickListener {
            val text = binding.inputText.text?.toString().orEmpty()
            binding.txtResult.text = nativeEcho(text) ?: "Rust вернул null"
        }

        binding.btnOutlined.setOnClickListener {
            Snackbar.make(binding.root, "Outlined кнопка нажата", Snackbar.LENGTH_LONG).show()
        }

        binding.btnText.setOnClickListener {
            Snackbar.make(binding.root, "Text кнопка нажата", Snackbar.LENGTH_LONG).show()
        }

        binding.fabDemo.setOnClickListener {
            MaterialAlertDialogBuilder(this)
                .setTitle("FloatingActionButton")
                .setMessage("FAB нажат")
                .setPositiveButton("OK", null)
                .show()
        }

        binding.switchDemo.setOnCheckedChangeListener { _, isChecked ->
            Snackbar.make(binding.root, "Switch: $isChecked", Snackbar.LENGTH_LONG).show()
        }

        binding.checkDemo.setOnCheckedChangeListener { _, isChecked ->
            Snackbar.make(binding.root, "CheckBox: $isChecked", Snackbar.LENGTH_LONG).show()
        }

        binding.sliderDemo.apply {
            valueFrom = 0f
            valueTo = 100f
            stepSize = 1f
            value = 40f
        }
        binding.sliderDemo.addOnChangeListener { _, value, _ ->
            binding.sliderValue.text = "Slider: ${value.toInt()}"
        }
    }

    companion object {
        init {
            System.loadLibrary("rustui")
        }
    }
}
