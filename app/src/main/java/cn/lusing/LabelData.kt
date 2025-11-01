package cn.lusing

import android.graphics.Color

// 定义文本样式
enum class LabelStyle {
    CURVED, // 弯曲（沿弧形）
    RADIAL  // 径向（从中心辐射）
}

/**
 * 描述单个文本标签的数据类
 * @param text 文本内容
 * @param color 文本颜色
 * @param style 文本样式
 */
data class LabelData(
    val text: String,
    val color: Int = Color.BLACK,
    val style: LabelStyle = LabelStyle.CURVED
)