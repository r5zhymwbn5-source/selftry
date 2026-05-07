<template>
  <div>
    <!-- 统计卡片行 -->
    <el-row :gutter="20">
      <el-col :xs="24" :sm="12" :md="6" v-for="item in statCards" :key="item.label">
        <div class="stat-card" @click="item.onClick && item.onClick()">
          <div class="stat-icon" :style="{ background: item.bg }">
            <el-icon :size="28"><component :is="item.icon" /></el-icon>
          </div>
          <div class="stat-value">{{ item.value }}</div>
          <div class="stat-label">{{ item.label }}</div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表行 -->
    <el-row :gutter="20" style="margin-top: 20px;">
      <el-col :xs="24" :md="12">
        <div class="chart-card">
          <h3>预约状态分布</h3>
          <div ref="pieChartRef" style="height: 350px;"></div>
        </div>
      </el-col>
      <el-col :xs="24" :md="12">
        <div class="chart-card">
          <h3>系统概览</h3>
          <div ref="barChartRef" style="height: 350px;"></div>
        </div>
      </el-col>
    </el-row>

    <!-- 公告列表 -->
    <div class="chart-card" style="margin-top: 20px;">
      <h3>系统公告</h3>
      <div v-if="noticeList.length === 0" style="text-align: center; padding: 40px; color: #909399;">
        暂无公告
      </div>
      <div v-for="item in noticeList" :key="item.id" class="notice-card">
        <div class="notice-title">{{ item.title }}</div>
        <div class="notice-time">{{ item.createTime }}</div>
        <div class="notice-content">{{ item.content }}</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, onUnmounted, nextTick } from 'vue'
import * as echarts from 'echarts'
import { getStatistics } from '../api/common'
import { getNoticeList } from '../api/notice'

const pieChartRef = ref(null)
const barChartRef = ref(null)
let pieChart = null
let barChart = null

// 统计数据
const stats = reactive({
  roomCount: 0,
  userCount: 0,
  todayBookingCount: 0,
  pendingCount: 0,
  approvedCount: 0
})

const noticeList = ref([])

// 统计卡片数据（带图标和颜色）
const statCards = ref([])

const loadData = async () => {
  try {
    const res = await getStatistics()
    Object.assign(stats, res.data)

    // 动态构造卡片数据
    statCards.value = [
      { label: '会议室总数', value: stats.roomCount, icon: 'Monitor', bg: 'linear-gradient(135deg, #667eea, #764ba2)' },
      { label: '用户总数', value: stats.userCount, icon: 'User', bg: 'linear-gradient(135deg, #f093fb, #f5576c)' },
      { label: '今日预约', value: stats.todayBookingCount, icon: 'Calendar', bg: 'linear-gradient(135deg, #4facfe, #00f2fe)' },
      { label: '待审核', value: stats.pendingCount, icon: 'Clock', bg: 'linear-gradient(135deg, #fa709a, #fee140)' }
    ]

    // 更新图表
    updateCharts()
  } catch (e) { /* 错误已在拦截器中处理 */ }

  // 加载公告
  try {
    const nRes = await getNoticeList()
    noticeList.value = nRes.data || []
  } catch (e) { /* */ }
}

const updateCharts = () => {
  nextTick(() => {
    initPieChart()
    initBarChart()
  })
}

// 饼图：预约状态分布
const initPieChart = () => {
  if (!pieChartRef.value) return
  if (pieChart) pieChart.dispose()
  pieChart = echarts.init(pieChartRef.value)
  pieChart.setOption({
    tooltip: { trigger: 'item' },
    legend: { bottom: '5%', left: 'center' },
    color: ['#e6a23c', '#67c23a', '#f56c6c', '#909399'],
    series: [{
      name: '预约状态',
      type: 'pie',
      radius: ['40%', '70%'],
      avoidLabelOverlap: false,
      itemStyle: { borderRadius: 6, borderColor: '#fff', borderWidth: 2 },
      label: { show: true, formatter: '{b}: {c}' },
      data: [
        { value: stats.pendingCount, name: '待审核' },
        { value: stats.approvedCount, name: '已通过' },
        { value: 0, name: '已驳回' },
        { value: 0, name: '已取消' }
      ]
    }]
  })
}

// 柱状图：系统概览
const initBarChart = () => {
  if (!barChartRef.value) return
  if (barChart) barChart.dispose()
  barChart = echarts.init(barChartRef.value)
  barChart.setOption({
    tooltip: { trigger: 'axis' },
    xAxis: {
      type: 'category',
      data: ['会议室', '用户', '今日预约', '待审核', '已通过']
    },
    yAxis: { type: 'value' },
    series: [{
      data: [
        { value: stats.roomCount, itemStyle: { color: '#667eea' } },
        { value: stats.userCount, itemStyle: { color: '#f5576c' } },
        { value: stats.todayBookingCount, itemStyle: { color: '#4facfe' } },
        { value: stats.pendingCount, itemStyle: { color: '#fa709a' } },
        { value: stats.approvedCount, itemStyle: { color: '#67c23a' } }
      ],
      type: 'bar',
      barWidth: '50%',
      itemStyle: { borderRadius: [8, 8, 0, 0] },
      label: { show: true, position: 'top' }
    }]
  })
}

onMounted(() => {
  loadData()
})

onUnmounted(() => {
  if (pieChart) pieChart.dispose()
  if (barChart) barChart.dispose()
})
</script>