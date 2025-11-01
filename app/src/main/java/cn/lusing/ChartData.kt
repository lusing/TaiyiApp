package cn.lusing

data class ChartData(
    // 中心圆的文本列表（垂直堆叠）
    val centerLabels: List<String>,
    // 第2圈的8个扇区，每个扇区是一个列（List<LabelData>）的列表
    val ring2Cells: List<List<List<LabelData>>>, // 8个扇区，每个扇区内可以有多列
    // 第3圈的16个扇区
    val ring3Cells: List<List<List<LabelData>>>, // 16个扇区，每个扇区内可以有多列
    // 第4圈的16个扇区
    val ring4Cells: List<List<List<LabelData>>>, // 16个扇区，每个扇区内可以有多列
    // 第5圈的16个扇区
    val ring5Cells: List<List<List<LabelData>>>  // 16个扇区，每个扇区内可以有多列
)