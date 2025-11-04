package com.example.palette

import android.graphics.BitmapFactory
import android.os.Build
import android.os.Bundle
import android.view.Gravity
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.palette.graphics.Palette

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.enterTransition = android.transition.Fade()
            window.returnTransition = android.transition.Slide().apply {
                slideEdge = Gravity.END
            }
            window.sharedElementEnterTransition = android.transition.ChangeImageTransform()
            window.sharedElementReturnTransition = android.transition.ChangeImageTransform()
        }

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val toolbar = findViewById<Toolbar>(R.id.appbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val imageView = findViewById<ImageView>(R.id.detailImage)
        val tvLightVibrant = findViewById<TextView>(R.id.tvLightVibrant)
        val tvMuted = findViewById<TextView>(R.id.tvMuted)
        val tvDarkMuted = findViewById<TextView>(R.id.tvDarkMuted)
        val tvLightMuted = findViewById<TextView>(R.id.tvLightMuted)

        val imageRes = intent.getIntExtra("imageRes", R.drawable.image1)
        imageView.setImageResource(imageRes)

        val bitmap = BitmapFactory.decodeResource(resources, imageRes)
        val palette = Palette.from(bitmap).generate()

        val vibrant = palette.getVibrantColor(0xFF6200EE.toInt())
        toolbar.setBackgroundColor(vibrant)

        val darkVibrant = palette.getDarkVibrantColor(0xFF3700B3.toInt())
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.statusBarColor = darkVibrant
        }

        tvLightVibrant.setBackgroundColor(palette.getLightVibrantColor(0xFFBB86FC.toInt()))
        tvLightVibrant.text = "Light Vibrant"

        tvMuted.setBackgroundColor(palette.getMutedColor(0xFF888888.toInt()))
        tvMuted.text = "Muted"

        tvDarkMuted.setBackgroundColor(palette.getDarkMutedColor(0xFF444444.toInt()))
        tvDarkMuted.text = "Dark Muted"

        tvLightMuted.setBackgroundColor(palette.getLightMutedColor(0xFFCCCCCC.toInt()))
        tvLightMuted.text = "Light Muted"
    }

    override fun onSupportNavigateUp(): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            finishAfterTransition()
        } else {
            finish()
        }
        return true
    }

    override fun onBackPressed() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            finishAfterTransition()
        } else {
            super.onBackPressed()
        }
    }
}
