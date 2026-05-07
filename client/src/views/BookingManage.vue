<template>
  <div>
    <!-- 操作栏 -->
    <div class="toolbar">
      <span style="font-size: 16px; font-weight: 600;">预约审核列表</span>
      <el-radio-group v-model="statusFilter" size="small">
        <el-radio-button :value="0">全部</el-radio-button>
        <el-radio-button :value="1">待审核</el-radio-button>
        <el-radio-button :value="2">已通过</el-radio-button>
        <el-radio-button :value="3">已驳回</el-radio-button>
        <el-radio-button :value="4">已取消</el-radio-button>
      </el-radio-group>
    </div>

    <!-- 预约表格 -->
    <div class="table-card">
      <el-table :data="filteredData" border stripe style="width: 100%;" v-loading="loading">
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="title" label="会议标题" min-width="150" />
        <el-table-column prop="roomName" label="会议室" width="120" />
        <el-table-column prop="userName" label="预约人" width="100" />
        <el-table-column prop="startTime" label="开始时间" width="170" />
        <el-table-column prop="endTime" label="结束时间" width="170" />
        <el-table-column label="状态" width="90">
          <template #default="{ row }">
            <el-tag :type="statusMap[row.status]?.type" size="small">{{ statusMap[row.status]?.label }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="adminComment" label="审核意见" min-width="150" />
        <el-table-column label="操作" width="200" fixed="right">
          <template #default="{ row }">
            <template v-if="row.status === 1">
              <el-popconfirm title="确定通过该预约吗？" @confirm="approve(row.id, 2)">
                <template #reference>
                  <el-button type="success" size="small" icon="Select">通过</el-button>
                </template>
              </el-popconfirm>
              <el-button type="danger" size="small" icon="CloseBold" @click="openReject(row)">驳回</el-button>
            </template>
            <span v-else style="color: #c0c4cc;">--</span>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 驳回原因弹窗 -->
    <el-dialog title="驳回预约" v-model="rejectVisible" width="400px">
      <el-input v-model="rejectComment" placeholder="请输入驳回原因" type="textarea" :rows="3" />
      <template #footer>
        <el-button @click="rejectVisible = false">取消</el-button>
        <el-button type="danger" @click="confirmReject">确认驳回</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getBookingList, approveBooking } from '../api/booking'

const tableData = ref([])
const loading = ref(false)
const statusFilter = ref(0)
const rejectVisible = ref(false)
const rejectId = ref(null)
const rejectComment = ref('')

const statusMap = {
  1: { label: '待审核', type: 'warning' },
  2: { label: '已通过', type: 'success' },
  3: { label: '已驳回', type: 'danger' },
  4: { label: '已取消', type: 'info' }
}

const filteredData = computed(() => {
  if (statusFilter.value === 0) return tableData.value
  return tableData.value.filter(item => item.status === statusFilter.value)
})

const loadData = async () => {
  loading.value = true
  try {
    const res = await getBookingList()
    tableData.value = res.data
  } catch (e) { /* */ }
  loading.value = false
}

const approve = async (id, status) => {
  try {
    await approveBooking(id, status, '已批准')
    ElMessage.success('审核通过')
    loadData()
  } catch (e) { /* */ }
}

const openReject = (row) => {
  rejectId.value = row.id
  rejectComment.value = ''
  rejectVisible.value = true
}

const confirmReject = async () => {
  try {
    await approveBooking(rejectId.value, 3, rejectComment.value || '驳回')
    ElMessage.success('已驳回')
    rejectVisible.value = false
    loadData()
  } catch (e) { /* */ }
}

onMounted(() => { loadData() })
</script>