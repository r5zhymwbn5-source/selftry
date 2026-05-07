<template>
  <div>
    <!-- 操作栏 -->
    <div class="toolbar">
      <el-input v-model="searchKey" placeholder="搜索会议室名称" style="width: 250px;" clearable prefix-icon="Search" />
      <el-button type="primary" @click="openDialog()" icon="Plus">新增会议室</el-button>
    </div>

    <!-- 会议室卡片列表 -->
    <el-row :gutter="20">
      <el-col :xs="24" :sm="12" :md="8" v-for="item in filteredData" :key="item.id" style="margin-bottom: 20px;">
        <div class="stat-card" style="padding: 0; overflow: hidden;">
          <!-- 会议室图片 -->
          <div style="height: 180px; background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); display: flex; align-items: center; justify-content: center; color: #fff; font-size: 48px;">
            <el-icon :size="64" v-if="!item.image"><Monitor /></el-icon>
            <img v-else :src="item.image" style="width: 100%; height: 100%; object-fit: cover;" />
          </div>
          <div style="padding: 16px;">
            <div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 8px;">
              <span style="font-size: 18px; font-weight: 600;">{{ item.name }}</span>
              <el-tag :type="item.status === 1 ? 'success' : 'danger'" size="small">
                {{ item.status === 1 ? '可用' : '不可用' }}
              </el-tag>
            </div>
            <div style="color: #909399; font-size: 13px; margin-bottom: 6px;">
              <el-icon><Location /></el-icon> {{ item.location }}
            </div>
            <div style="color: #909399; font-size: 13px; margin-bottom: 6px;">
              <el-icon><User /></el-icon> 容纳 {{ item.capacity }} 人
            </div>
            <div style="color: #606266; font-size: 13px; margin-bottom: 12px; display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden;">
              {{ item.equipment || '暂无设备信息' }}
            </div>
            <div style="display: flex; gap: 8px;">
              <el-button type="primary" size="small" @click="openDialog(item)" icon="Edit">编辑</el-button>
              <el-popconfirm title="确定删除该会议室吗？" @confirm="handleDelete(item.id)">
                <template #reference>
                  <el-button type="danger" size="small" icon="Delete">删除</el-button>
                </template>
              </el-popconfirm>
            </div>
          </div>
        </div>
      </el-col>
    </el-row>

    <!-- 新增/编辑弹窗 -->
    <el-dialog :title="isEdit ? '编辑会议室' : '新增会议室'" v-model="dialogVisible" width="550px" destroy-on-close>
      <el-form :model="form" :rules="rules" ref="formRef" label-width="80px">
        <el-form-item label="名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入会议室名称" />
        </el-form-item>
        <el-form-item label="位置" prop="location">
          <el-input v-model="form.location" placeholder="请输入所在位置" />
        </el-form-item>
        <el-form-item label="容纳人数" prop="capacity">
          <el-input-number v-model="form.capacity" :min="1" :max="500" />
        </el-form-item>
        <el-form-item label="设备">
          <el-input v-model="form.equipment" placeholder="请输入配备设备" type="textarea" :rows="2" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" placeholder="请输入描述信息" type="textarea" :rows="3" />
        </el-form-item>
        <el-form-item label="状态">
          <el-switch v-model="form.status" :active-value="1" :inactive-value="0" active-text="可用" inactive-text="不可用" />
        </el-form-item>
        <el-form-item label="图片">
          <el-upload
            class="avatar-uploader"
            :action="uploadUrl"
            :headers="{}"
            :show-file-list="false"
            :on-success="handleUploadSuccess"
            :before-upload="beforeUpload"
          >
            <img v-if="form.image" :src="form.image" class="avatar-img" />
            <el-icon v-else class="avatar-uploader-icon"><Plus /></el-icon>
          </el-upload>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getRoomList, addRoom, updateRoom, deleteRoom } from '../api/room'

const tableData = ref([])
const searchKey = ref('')
const dialogVisible = ref(false)
const isEdit = ref(false)
const formRef = ref(null)
const uploadUrl = '/api/file/upload'

const form = reactive({
  id: null,
  name: '',
  location: '',
  capacity: 10,
  equipment: '',
  description: '',
  image: '',
  status: 1
})

const rules = {
  name: [{ required: true, message: '请输入会议室名称', trigger: 'blur' }],
  location: [{ required: true, message: '请输入所在位置', trigger: 'blur' }],
  capacity: [{ required: true, message: '请输入容纳人数', trigger: 'blur' }]
}

const filteredData = computed(() => {
  if (!searchKey.value) return tableData.value
  const key = searchKey.value.toLowerCase()
  return tableData.value.filter(item => item.name.toLowerCase().includes(key))
})

const loadData = async () => {
  const res = await getRoomList()
  tableData.value = res.data
}

const openDialog = (row) => {
  if (row) {
    isEdit.value = true
    Object.assign(form, row)
  } else {
    isEdit.value = false
    Object.assign(form, { id: null, name: '', location: '', capacity: 10, equipment: '', description: '', image: '', status: 1 })
  }
  dialogVisible.value = true
}

const handleUploadSuccess = (res) => {
  if (res.code === 200) {
    form.image = res.data
  } else {
    ElMessage.error('图片上传失败')
  }
}

const beforeUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  if (!isImage) ElMessage.error('只能上传图片文件')
  return isImage
}

const handleSave = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  try {
    if (isEdit.value) {
      await updateRoom(form)
      ElMessage.success('更新成功')
    } else {
      await addRoom(form)
      ElMessage.success('新增成功')
    }
    dialogVisible.value = false
    loadData()
  } catch (e) { /* */ }
}

const handleDelete = async (id) => {
  try {
    await deleteRoom(id)
    ElMessage.success('删除成功')
    loadData()
  } catch (e) { /* */ }
}

onMounted(() => { loadData() })
</script>