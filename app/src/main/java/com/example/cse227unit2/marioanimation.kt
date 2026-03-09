package com.example.cse227unit2

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class marioanimation : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_marioanimation)

        val imageView = findViewById<ImageView>(R.id.imageview)

        val btnFadeIn = findViewById<Button>(R.id.btnfadein)
        val btnFadeOut = findViewById<Button>(R.id.btnfadeout)
        val btnMove = findViewById<Button>(R.id.btnmove)
        val btnMoveVertical = findViewById<Button>(R.id.btnmovevertical)
        val btnRotate = findViewById<Button>(R.id.btnrotate)
        val btnScale = findViewById<Button>(R.id.btnscale)
        val btnShake = findViewById<Button>(R.id.btnshake)
        val btnSwing = findViewById<Button>(R.id.btnswing)
        val btnZoomIn = findViewById<Button>(R.id.btnzoomin)
        val btnZoomOut = findViewById<Button>(R.id.btnzoomout)

        btnFadeIn.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.fadein)
            )
        }

        btnFadeOut.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.fadeout)
            )
        }

        btnMove.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.move)
            )
        }

        btnMoveVertical.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.movevertical)
            )
        }

        btnRotate.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.rotate)
            )
        }

        btnScale.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.scale)
            )
        }

        btnShake.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.shake)
            )
        }

        btnSwing.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.swing)
            )
        }

        btnZoomIn.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.zoomin)
            )
        }

        btnZoomOut.setOnClickListener {
            imageView.startAnimation(
                AnimationUtils.loadAnimation(this, R.anim.zoomout)
            )
        }
    }
}
