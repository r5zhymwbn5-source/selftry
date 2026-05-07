<template>
  <div>
    <!-- 操作栏 -->
    <div class="toolbar">
      <span style="font-size: 16px; font-weight: 600;">我的预约记录</span>
      <el-button type="primary" @click="openDialog()" icon="Plus">预约会议室</el-button>
    </div>

    <!-- 预约列表 -->
    <div class="table-card">
      <el-table :data="tableData" border stripe style="width: 100%;" v-loading="loading">
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="title" label="会议标题" min-width="150" />
        <el-table-column prop="roomName" label="会议室" width="120" />
        <el-table-column prop="startTime" label="开始时间" width="170" />
        <el-table-column prop="endTime" label="结束时间" width="170" />
        <el-table-column label="状态" width="90">
          <template #default="{ row }">
            <el-tag :type="statusMap[row.status]?.type" size="small">{{ statusMap[row.status]?.label }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="adminComment" label="审核意见" min-width="150" />
        <el-table-column label="操作" width="100" fixed="right">
          <template #default="{ row }">
            <el-popconfirm
              v-if="row.status === 1"
              title="确定取消该预约吗？"
              @confirm="handleCancel(row.id)"
            >
              <template #reference>
                <el-button type="danger" size="small" icon="Close">取消</el-button>
              </template>
            </el-popconfirm>
            <span v-else style="color: #c0c4cc;">--</span>
          </template>
        </el-table-column>
      </el-table>
    </div>

    <!-- 预约弹窗 -->
    <el-dialog title="预约会议室" v-model="dialogVisible" width="500px" destroy-on-close>
      <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="会议室" prop="roomId">
          <el-select v-model="form.roomId" placeholder="请选择会议室" style="width: 100%;">
            <el-option
              v-for="item in roomList"
              :key="item.id"
              :label="item.name + '（容纳' + item.capacity + '人）'"
              :value="item.id"
              :disabled="item.status === 0"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="会议标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入会议标题" />
        </el-form-item>
        <el-form-item label="开始时间" prop="startTime">
          <el-date-picker v-model="form.startTime" type="datetime" placeholder="选择开始时间"
            format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%;" />
        </el-form-item>
        <el-form-item label="结束时间" prop="endTime">
          <el-date-picker v-model="form.endTime" type="datetime" placeholder="选择结束时间"
            format="YYYY-MM-DD HH:mm:ss" value-format="YYYY-MM-DD HH:mm:ss" style="width: 100%;" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">提交预约</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getMyBookingList, addBooking, cancelBooking } from '../api/booking'
import { getRoomList } from '../api/room'

const tableData = ref([])
const roomList = ref([])
const loading = ref(false)
const dialogVisible = ref(false)
const formRef = ref(null)

// 当前登录用户
const user = ref(JSON.parse(localStorage.getItem('user') || '{}'))

const form = reactive({
  roomId: null,
  title: '',
  startTime: '',
  endTime: ''
})

const rules = {
  roomId: [{ required: true, message: '请选择会议室', trigger: 'change' }],
  title: [{ required: true, message: '请输入会议标题', trigger: 'blur' }],
  startTime: [{ required: true, message: '请选择开始时间', trigger: 'change' }],
  endTime: [{ required: true, message: '请选择结束时间', trigger: 'change' }]
}

const statusMap = {
  1: { label: '待审核', type: 'warning' },
  2: { label: '已通过', type: 'success' },
  3: { label: '已驳回', type: 'danger' },
  4: { label: '已取消', type: 'info' }
}

const loadData = async () => {
  loading.value = true
  try {
    const res = await getMyBookingList(user.value.id)
    tableData.value = res.data
  } catch (e) { /* */ }
  loading.value = false
}

const loadRooms = async () => {
  const res = await getRoomList()
  roomList.value = res.data
}

const openDialog = () => {
  Object.assign(form, { roomId: null, title: '', startTime: '', endTime: '' })
  dialogVisible.value = true
}

const handleSave = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  try {
    await addBooking({ ...form, userId: user.value.id, status: 1 })
    ElMessage.success('预约提交成功，请等待管理员审核')
    dialogVisible.value = false
    loadData()
  } catch (e) {
    ElMessage.error('预约提交失败：' + (e.response?.data?.message || '请检查时间是否冲突'))
  }
}

const handleCancel = async (id) => {
  try {
    await cancelBooking(id)
    ElMessage.success('预约已取消')
    loadData()
  } catch (e) { /* */ }
}

onMounted(() => {
  loadData()
  loadRooms()
})
</script>