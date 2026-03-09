package com.example.cse227unit2

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class MyTrafficLightsView(context: Context) : View(context) {

    private val paint = Paint()

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        paint.style = Paint.Style.FILL

        // Draw Red Light
        paint.color = Color.RED
        canvas.drawCircle(width / 2f, 200f, 100f, paint)

        // Draw Yellow Light
        paint.color = Color.YELLOW
        canvas.drawCircle(width / 2f, 450f, 100f, paint)

        // Draw Green Light
        paint.color = Color.GREEN
        canvas.drawCircle(width / 2f, 700f, 100f, paint)
    }
}
