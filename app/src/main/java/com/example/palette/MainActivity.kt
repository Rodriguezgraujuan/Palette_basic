package com.example.palette

import android.app.ActivityOptions
import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.widget.Toolbar
import androidx.palette.graphics.Palette
import com.google.android.material.appbar.CollapsingToolbarLayout
import android.view.animation.AnimationUtils


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar = findViewById<Toolbar>(R.id.appbar)
        val ctlLayout = findViewById<CollapsingToolbarLayout>(R.id.ctlLayout)
        val recView = findViewById<RecyclerView>(R.id.recview)
        setSupportActionBar(toolbar)


        val items = ArrayList<Tarjeta>()
        items.add(Tarjeta(R.drawable.image1))
        items.add(Tarjeta(R.drawable.image2))
        items.add(Tarjeta(R.drawable.image3))
        items.add(Tarjeta(R.drawable.image4))
        items.add(Tarjeta(R.drawable.image5))
        items.add(Tarjeta(R.drawable.image6))
        items.add(Tarjeta(R.drawable.image7))
        items.add(Tarjeta(R.drawable.image8))

        recView.setHasFixedSize(true)

        val adaptador = CardsAdapter(items)
        recView.adapter = adaptador
        recView.layoutManager = LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false)

        adaptador.onClick = { view ->
            val pos = recView.getChildAdapterPosition(view)
            val item = items[pos]

            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("imageRes", item.imagen)

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                val sharedImageView = view.findViewById<ImageView>(R.id.image1)
                val options = ActivityOptions.makeSceneTransitionAnimation(
                    this,
                    sharedImageView,
                    "sharedImage"
                )
                startActivity(intent, options.toBundle())
            } else {
                startActivity(intent)
            }
        }

    }

}