// /app/src/main/java/cn/lusing/TaiyiChartView.kt
package cn.lusing

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Typeface
import android.util.AttributeSet
import android.view.View
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

class TaiyiChartView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val linePaint: Paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val textPaint: Paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private val path: Path = Path()
    private val arcRect: RectF = RectF()

    private var chartData: ChartData? = null

    // 绘图坐标和半径
    private var cx: Float = 0f
    private var cy: Float = 0f
    private val radii = FloatArray(5)

    init {
        linePaint.style = Paint.Style.STROKE
        linePaint.color = Color.rgb(160, 130, 70) // 类似图中的棕褐色
        linePaint.strokeWidth = 3f

        textPaint.textAlign = Paint.Align.CENTER
        textPaint.typeface = Typeface.DEFAULT_BOLD
    }

    /**
     * 设置图表数据并触发重绘
     */
    fun setData(data: ChartData) {
        this.chartData = data
        invalidate() // 请求重绘
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val width = MeasureSpec.getSize(widthMeasureSpec)
        val height = MeasureSpec.getSize(heightMeasureSpec)
        val size = min(width, height)
        // 强制View为正方形
        setMeasuredDimension(size, size)
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        // 更新绘图参数
        cx = w / 2f
        cy = h / 2f

        val maxRadius = min(cx, cy) * 0.98f // 留一点边距

        // 定义5个圆的半径比例
        radii[0] = maxRadius * 0.18f // 中心
        radii[1] = maxRadius * 0.36f
        radii[2] = maxRadius * 0.54f
        radii[3] = maxRadius * 0.72f
        radii[4] = maxRadius * 1.0f  // 最外
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.rgb(240, 230, 210)) // 绘制米黄色背景

        drawCircles(canvas)
        drawSectorLines(canvas)
        drawChartText(canvas)
    }

    private fun drawCircles(canvas: Canvas) {
        for (r in radii) {
            canvas.drawCircle(cx, cy, r, linePaint)
        }
    }

    private fun drawSectorLines(canvas: Canvas) {
        // 绘制第3, 4, 5层的16条分割线 (从r2到r5)
        val sectors16 = 16
        val angleStep16 = 360f / sectors16 // 22.5度

        for (i in 0 until sectors16) {
            // 注意：-90度是让0度角在顶部正中
            val angleRad = Math.toRadians(i * angleStep16 - 90.0)
            val cos = cos(angleRad).toFloat()
            val sin = sin(angleRad).toFloat()

            val startX = cx + radii[1] * cos
            val startY = cy + radii[1] * sin
            val endX = cx + radii[4] * cos
            val endY = cy + radii[4] * sin
            canvas.drawLine(startX, startY, endX, endY, linePaint)
        }

        // 绘制第2层的8条分割线 (从r1到r2)
        val sectors8 = 8
        val angleStep8 = 360f / sectors8 // 45度

        for (i in 0 until sectors8) {
            val angleRad = Math.toRadians(i * angleStep8 - 90.0)
            val cos = cos(angleRad).toFloat()
            val sin = sin(angleRad).toFloat()

            val startX = cx + radii[0] * cos
            val startY = cy + radii[0] * sin
            val endX = cx + radii[1] * cos
            val endY = cy + radii[1] * sin
            canvas.drawLine(startX, startY, endX, endY, linePaint)
        }
    }

    private fun drawChartText(canvas: Canvas) {
        val data = chartData ?: return // 如果没有数据，则不绘制

        // 1. 绘制中心文本
        drawCenterText(canvas, data.centerLabels)

        // 2. 绘制第2圈 (8扇区)
        val angleStep8 = 45f
        for (i in 0 until 8) {
            drawCellColumns(
                canvas, data.ring2Cells[i],
                radii[0], radii[1],
                i * angleStep8 - 90f, angleStep8
            )
        }

        // 3. 绘制第3, 4, 5圈 (16扇区)
        val angleStep16 = 22.5f
        val ringRadii = listOf(radii[1] to radii[2], radii[2] to radii[3], radii[3] to radii[4])
        val ringData = listOf(data.ring3Cells, data.ring4Cells, data.ring5Cells)

        for (ringIndex in ringData.indices) {
            val (innerR, outerR) = ringRadii[ringIndex]
            val cellDataList = ringData[ringIndex]

            for (i in 0 until 16) {
                drawCellColumns(
                    canvas, cellDataList[i],
                    innerR, outerR,
                    i * angleStep16 - 90f, angleStep16
                )
            }
        }
    }

    private fun drawCenterText(canvas: Canvas, labels: List<String>) {
        if (labels.isEmpty()) return
        val numLabels = labels.size
        val cellHeight = radii[0] * 2
        // 动态计算字体大小
        val textSize = (cellHeight * 0.8f / numLabels).coerceAtMost(radii[0] * 0.5f)
        textPaint.textSize = textSize
        textPaint.color = Color.BLACK

        val yStep = cellHeight / (numLabels + 1)
        val startY = cy - cellHeight / 2f + yStep

        for (i in labels.indices) {
            val y = startY + i * yStep
            canvas.drawText(labels[i], cx, y + textSize / 3, textPaint)
        }
    }

    /**
     * 绘制一个单元格内的多列文本
     * @param columns 一个单元格内的所有列，每列是List<LabelData>
     * @param innerR 单元格内半径
     * @param outerR 单元格外半径
     * @param startAngle 单元格起始角度
     * @param sweepAngle 单元格扫过角度
     */
    private fun drawCellColumns(
        canvas: Canvas,
        columns: List<List<LabelData>>,
        innerR: Float,
        outerR: Float,
        startAngle: Float,
        sweepAngle: Float
    ) {
        if (columns.isEmpty()) return

        val numCols = columns.size
        val colWidthAngle = sweepAngle / numCols // 每个子列的角度

        for (colIndex in columns.indices) {
            val labelsInColumn = columns[colIndex]
            val colStartAngle = startAngle + colIndex * colWidthAngle

            // 绘制单个列的标签
            drawLabelsInSingleColumn(
                canvas,
                labelsInColumn,
                innerR,
                outerR,
                colStartAngle,
                colWidthAngle
            )
        }
    }

    /**
     * 在一个**单列**内绘制多个堆叠的弧形文本
     * @param labels 要绘制的文本列表
     * @param innerR 单元格的内半径
     * @param outerR 单元格的外半径
     * @param startAngle 单元格的起始角度 (度)
     * @param sweepAngle 单元格的扫过角度 (度)
     */
    private fun drawLabelsInSingleColumn(
        canvas: Canvas,
        labels: List<LabelData>,
        innerR: Float,
        outerR: Float,
        startAngle: Float,
        sweepAngle: Float
    ) {
        if (labels.isEmpty()) return

        val numLabels = labels.size
        val columnHeight = outerR - innerR // 当前列的高度
        val labelRowHeight = columnHeight / numLabels // 每行标签的高度

        // 动态计算字体大小
        textPaint.textSize = (labelRowHeight * 0.6f).coerceIn(12f, 40f)

        for ((index, label) in labels.withIndex()) {
            textPaint.color = label.color

            // 计算此标签所在的弧线的半径
            // (index + 0.5f) 使其位于子行中间
            val textRadius = innerR + labelRowHeight * (index + 0.5f)

            if (label.style == LabelStyle.CURVED) {
                // 绘制弯曲文本
                arcRect.set(cx - textRadius, cy - textRadius, cx + textRadius, cy + textRadius)
                path.reset()
                path.addArc(arcRect, startAngle, sweepAngle)
                // vOffset: 稍微向上偏移一点，使其在视觉上居中
                canvas.drawTextOnPath(label.text, path, 0f, textPaint.textSize / 3, textPaint)
            } else {
                // 绘制径向文本
                drawRadialLabel(canvas, label.text, textRadius, startAngle + sweepAngle / 2)
            }
        }
    }

    /**
     * 绘制径向文本
     */
    private fun drawRadialLabel(canvas: Canvas, text: String, radius: Float, angle: Float) {
        canvas.save()
        val angleRad = Math.toRadians(angle.toDouble())
        val x = cx + radius * cos(angleRad).toFloat()
        val y = cy + radius * sin(angleRad).toFloat()

        // 旋转画布以使文本径向
        // 90度偏移 + 处理上下颠倒
        var rotation = angle + 90
        if (angle > 90 && angle < 270) {
            rotation += 180f
        }

        canvas.rotate(rotation, x, y)
        canvas.drawText(text, x, y + textPaint.textSize / 3, textPaint)
        canvas.restore()
    }
}