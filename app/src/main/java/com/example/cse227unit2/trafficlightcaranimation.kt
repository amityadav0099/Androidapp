package com.example.cse227unit2
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.view.View

class trafficlightcaranimation(context: Context) : View(context) , Runnable {

    private val paint: Paint = Paint()
    private var lightState = 0
    private var xcar = 500f

    private var animationThread: Thread? = null

    init {
        animationThread = Thread(this)
        animationThread?.start()
    }

    override fun run() {
        while (true) {
            try {
                Thread.sleep(5000)
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }

            lightState = (lightState + 1) % 3

            xcar += 20f
            if (xcar > width) {
                xcar = -400f
            }
            postInvalidate()
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Traffic light box
        paint.color = Color.BLACK
        paint.strokeWidth = 20f
        paint.style = Paint.Style.FILL
        canvas.drawRect(100f, 120f, 500f, 1000f, paint)

        // Red light
        // paint.color = Color.RED
        paint.color = if (lightState == 0) Color.RED else Color.GRAY
        canvas.drawCircle(300f, 260f, 100f, paint)

        // Yellow light
        //paint.color = Color.YELLOW
        paint.color = if (lightState == 1) Color.YELLOW else Color.GRAY
        canvas.drawCircle(300f, 520f, 100f, paint)

        // Green light
        //paint.color = Color.GREEN
        paint.color = if (lightState == 2) Color.GREEN else Color.GRAY
        canvas.drawCircle(300f, 780f, 100f, paint)

        paint.color = Color.BLUE
        paint.style = Paint.Style.FILL_AND_STROKE
        canvas.drawRect(xcar, 1480f, xcar + 500f, 1000f, paint)
        paint.color = Color.MAGENTA
        canvas.drawRect(xcar + 120f, 1400f, xcar + 300f, 300f, paint)
        paint.color = Color.BLACK
        canvas.drawCircle(xcar + 100f, 1550f, 40f, paint)
        canvas.drawCircle(xcar + 100f, 1550f, 40f, paint)
    }
}