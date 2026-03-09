package com.example.cse227unit2

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class IndianFlagView(context: Context): View(context){
    private val paint = Paint()
    override fun onDraw(canvas: Canvas){
        super.onDraw(canvas)
        paint.color = Color.GRAY
        canvas.drawPaint(paint)
        canvas.drawRect(150f, 200f, 100f.toFloat(), 900f, paint)
        paint.color = Color.rgb(255, 119, 34)
        canvas.drawRect(100f, 250f, 750f, 350f, paint)
        paint.color= Color.WHITE
        canvas.drawRect(100f, 350f, 750f, 450f, paint)
        paint.color = Color.GREEN
        canvas.drawRect(100f, 450f, 750f, 550f, paint)
        paint.color = Color.BLUE
        canvas.drawCircle(400f, 400f, 50f, paint)
    }
}