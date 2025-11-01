package cn.lusing

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import cn.lusing.databinding.ActivityMainBinding
import android.widget.Toast
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. 获取当前年份并设置为默认值
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        binding.editTextYear.setText(currentYear.toString())

        // 2. 为“排盘”按钮设置点击事件
        binding.buttonGenerate.setOnClickListener {
            val yearString = binding.editTextYear.text.toString()

            if (yearString.isEmpty()) {
                Toast.makeText(this, "请输入年份", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val year = yearString.toInt()
                if (year < 1900 || year > 2100) { // 基本的年份验证
                    Toast.makeText(this, "请输入一个有效的年份 (1900-2100)", Toast.LENGTH_SHORT).show()
                } else {
                    // 年份有效，生成图表
                    val chartData = generateChartData(year)
                    binding.taiyiChart.setData(chartData)
                }
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "年份格式无效", Toast.LENGTH_SHORT).show()
            }
        }

        // 3. (可选) 加载应用时，立即为默认年份排盘
        // 如果您希望应用启动时图表是空白的，请注释掉下面两行
        val chartData = generateChartData(currentYear)
        binding.taiyiChart.setData(chartData)
    }

    /**
     * 创建一个模拟的图表数据
     * (已更新为 List<List<List<LabelData>>> 结构)
     */
    private fun generateChartData(year: Int): ChartData {
        val blue = Color.BLUE
        val red = Color.RED
        val black = Color.BLACK
        val orange = Color.rgb(255, 100, 0)

        // 1. 中心
        val center = listOf("五")

        // 2. 第2圈 (8个) - 格式: List<List<LabelData>> (1列)
        val ring2 = MutableList(8) { mutableListOf<List<LabelData>>() }
        ring2[0] = mutableListOf(listOf(LabelData("二", black, LabelStyle.RADIAL)))
        ring2[1] = mutableListOf(listOf(LabelData("七", black, LabelStyle.RADIAL)))
        ring2[2] = mutableListOf(listOf(LabelData("六", black, LabelStyle.RADIAL)))
        ring2[3] = mutableListOf(listOf(LabelData("一", black, LabelStyle.RADIAL)))
        ring2[4] = mutableListOf(listOf(LabelData("八", black, LabelStyle.RADIAL)))
        ring2[5] = mutableListOf(listOf(LabelData("三", black, LabelStyle.RADIAL)))
        ring2[6] = mutableListOf(listOf(LabelData("四", black, LabelStyle.RADIAL)))
        ring2[7] = mutableListOf(listOf(LabelData("九", black, LabelStyle.RADIAL)))

        // 3. 第3圈 (16个) - 格式: List<List<LabelData>> (1列)
        val ring3 = MutableList(16) { mutableListOf<List<LabelData>>() }
        ring3[0] = mutableListOf(listOf(LabelData("巳", black)))
        ring3[1] = mutableListOf(listOf(LabelData("午", black)))
        ring3[2] = mutableListOf(listOf(LabelData("未", black)))
        ring3[3] = mutableListOf(listOf(LabelData("坤", black, LabelStyle.RADIAL))) // 样式设为径向
        ring3[4] = mutableListOf(listOf(LabelData("申", black)))
        ring3[5] = mutableListOf(listOf(LabelData("酉", black)))
        ring3[6] = mutableListOf(listOf(LabelData("戌", black)))
        ring3[7] = mutableListOf(listOf(LabelData("乾", black, LabelStyle.RADIAL))) // 样式设为径向
        ring3[8] = mutableListOf(listOf(LabelData("亥", black)))
        ring3[9] = mutableListOf(listOf(LabelData("子", black)))
        ring3[10] = mutableListOf(listOf(LabelData("丑", black)))
        ring3[11] = mutableListOf(listOf(LabelData("艮", black, LabelStyle.RADIAL))) // 样式设为径向
        ring3[12] = mutableListOf(listOf(LabelData("寅", black)))
        ring3[13] = mutableListOf(listOf(LabelData("卯", black)))
        ring3[14] = mutableListOf(listOf(LabelData("辰", black)))
        ring3[15] = mutableListOf(listOf(LabelData("巽", black, LabelStyle.RADIAL))) // 样式设为径向

        // 4. 第4圈 (16个) - 格式: List<List<LabelData>> (1列)
        // (您之前 ring4 的格式已经是 List<List<LabelData>>，这里保持一致并添加样式)
        val ring4 = MutableList(16) { mutableListOf<List<LabelData>>() }
        ring4[0] = mutableListOf(listOf(LabelData("大神", blue, LabelStyle.RADIAL)))
        ring4[1] = mutableListOf(listOf(LabelData("大威", blue, LabelStyle.RADIAL)))
        ring4[2] = mutableListOf(listOf(LabelData("天道", blue, LabelStyle.RADIAL)))
        ring4[3] = mutableListOf(listOf(LabelData("大武", blue, LabelStyle.RADIAL)))
        ring4[4] = mutableListOf(listOf(LabelData("武德", blue, LabelStyle.RADIAL)))
        ring4[5] = mutableListOf(listOf(LabelData("大簇", blue, LabelStyle.RADIAL)))
        ring4[6] = mutableListOf(listOf(LabelData("阴主", blue, LabelStyle.RADIAL)))
        ring4[7] = mutableListOf(listOf(LabelData("阴德", blue, LabelStyle.RADIAL)))
        ring4[8] = mutableListOf(listOf(LabelData("大义", blue, LabelStyle.RADIAL)))
        ring4[9] = mutableListOf(listOf(LabelData("地主", blue, LabelStyle.RADIAL)))
        ring4[10] = mutableListOf(listOf(LabelData("阳德", blue, LabelStyle.RADIAL)))
        ring4[11] = mutableListOf(listOf(LabelData("和德", blue, LabelStyle.RADIAL)))
        ring4[12] = mutableListOf(listOf(LabelData("吕申", blue, LabelStyle.RADIAL)))
        ring4[13] = mutableListOf(listOf(LabelData("高从", blue, LabelStyle.RADIAL)))
        ring4[14] = mutableListOf(listOf(LabelData("太阳", blue, LabelStyle.RADIAL)))
        ring4[15] = mutableListOf(listOf(LabelData("大炅", blue, LabelStyle.RADIAL)))

        // 5. 第5圈 (16个) - **应用 "超过3个分两列" 逻辑**
        val ring5 = MutableList(16) { mutableListOf<List<LabelData>>() }

        // 3个标签 (<= 3)，保持1列
        ring5[0] = mutableListOf(
            listOf(
                LabelData("太岁", blue),
                LabelData("君基", blue),
                LabelData("阳九", blue)
            )
        )

        // 4个标签 (> 3)，分为2列
        ring5[1] = mutableListOf(
            listOf(LabelData("太乙", red), LabelData("客参", blue)), // 第1列
            listOf(LabelData("小游", blue), LabelData("地乙", blue))  // 第2列
        )

        // [2] 为空

        // 2个标签 (<= 3)，保持1列
        ring5[3] = mutableListOf(
            listOf(
                LabelData("文昌", blue),
                LabelData("定参", blue)
            )
        )

        // 1个标签 (<= 3)，保持1列
        ring5[4] = mutableListOf(listOf(LabelData("合神", blue)))

        // 2个标签 (<= 3)，保持1列
        ring5[5] = mutableListOf(
            listOf(
                LabelData("四神", blue),
                LabelData("计神", blue)
            )
        )

        // 1个标签 (<= 3)，保持1列
        ring5[6] = mutableListOf(listOf(LabelData("飞符", blue)))

        // 1个标签 (<= 3)，保持1列
        ring5[7] = mutableListOf(listOf(LabelData("五福", blue)))

        // 2个标签 (<= 3)，保持1列
        ring5[8] = mutableListOf(
            listOf(
                LabelData("臣基", blue),
                LabelData("百六", blue)
            )
        )

        // 2个标签 (<= 3)，保持1列
        ring5[9] = mutableListOf(
            listOf(
                LabelData("主大", blue),
                LabelData("始击", blue)
            )
        )

        // [10], [11], [12] 为空

        // 4个标签 (> 3)，分为2列
        ring5[13] = mutableListOf(
            listOf(LabelData("主参", blue), LabelData("客大", blue)), // 第1列
            listOf(LabelData("大游", blue), LabelData("民基", blue))  // 第2列
        )

        // [14] 为空

        // 2个标签 (<= 3)，保持1列
        ring5[15] = mutableListOf(
            listOf(
                LabelData("定大", blue),
                LabelData("定目", blue)
            )
        )

        // 返回符合新数据结构的 ChartData 对象
        return ChartData(
            centerLabels = center,
            ring2Cells = ring2,
            ring3Cells = ring3,
            ring4Cells = ring4,
            ring5Cells = ring5
        )
    }
}