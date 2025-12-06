package com.hypaintbrush.app.view

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View

class CircleColorView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private var fillColor: Int = 0xFF000000.toInt()
    private var backgroundColor: Int = 0xFFFFFFFF.toInt()
    private var strokeWidth: Float = 4f

    private val paint = Paint().apply {
        isAntiAlias = true
        style = Paint.Style.FILL
    }

    private val strokePaint = Paint().apply {
        isAntiAlias = true
        style = Paint.Style.STROKE
    }

    fun setColors(fillColor: Int, backgroundColor: Int) {
        this.fillColor = fillColor
        this.backgroundColor = backgroundColor
        invalidate()
    }

    fun setFillColor(color: Int) {
        this.fillColor = color
        invalidate()
    }

    override fun setBackgroundColor(color: Int) {
        this.backgroundColor = color
        invalidate()
    }

    fun setStrokeWidth(width: Float) {
        this.strokeWidth = width
        invalidate()
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val centerX = width / 2f
        val centerY = height / 2f
        val radius = (minOf(width, height) / 2f) - strokeWidth / 2f

        // 绘制背景圆（边框）
        if (backgroundColor != fillColor && strokeWidth > 0) {
            strokePaint.color = backgroundColor
            strokePaint.strokeWidth = strokeWidth
            canvas.drawCircle(centerX, centerY, radius + strokeWidth / 2f, strokePaint)
        }

        // 绘制填充圆
        paint.color = fillColor
        canvas.drawCircle(centerX, centerY, radius, paint)
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val size = minOf(
            MeasureSpec.getSize(widthMeasureSpec),
            MeasureSpec.getSize(heightMeasureSpec)
        )
        setMeasuredDimension(size, size)
    }
}

