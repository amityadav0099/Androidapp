package com.example.cse227unit2

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class MyCanvas(context: Context) : View(context) {
    private val paint: Paint = Paint()
    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        paint.color = Color.MAGENTA
        paint.strokeWidth = 30f

        canvas.drawLine(100f, 100f, 500f, 500f, paint)

        paint.color = Color.BLUE
        canvas.drawCircle(300f, 300f, 200f, paint)

        paint.color = Color.GREEN
        canvas.drawRect(400f, 400f, 600f, 600f, paint)

        paint.color = Color.RED
        paint.textSize = 70f
        canvas.drawText("Hello World!", 100f, 100f, paint)


    }


}