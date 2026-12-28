package com.example.rustui

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.rustui.databinding.ActivityMainBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    /** Реализация на Rust: rust/src/lib.rs, Java_com_example_rustui_MainActivity_nativeEcho. */
    private external fun nativeEcho(input: String): String?

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime()
            )
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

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

        // M3 Switch: во включённом состоянии на бегунке — галочка (аналог Compose thumbContent).
        val defaultThumb = binding.switchDemo.thumbDrawable
        val checkIcon = AppCompatResources.getDrawable(
            this,
            com.google.android.material.R.drawable.ic_m3_chip_check
        )?.mutate()?.apply {
            setTint(ContextCompat.getColor(this@MainActivity, R.color.on_surface_variant))
        }
        binding.switchDemo.setOnCheckedChangeListener { _, isChecked ->
            binding.switchDemo.thumbDrawable = if (isChecked) checkIcon else defaultThumb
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
