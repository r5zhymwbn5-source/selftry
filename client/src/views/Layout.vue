<template>
  <div class="main-layout">
    <!-- 左侧菜单栏 -->
    <div class="sidebar">
      <div class="logo">java1234会议室预约</div>
      <div class="menu-list">
        <div
          v-for="item in menuItems"
          :key="item.path"
          class="menu-item"
          :class="{ active: currentPath === item.path }"
          @click="navigate(item.path)"
        >
          <el-icon><component :is="item.icon" /></el-icon>
          {{ item.title }}
        </div>
      </div>
    </div>
    <!-- 右侧内容区 -->
    <div class="main-content">
      <!-- 顶栏 -->
      <div class="header">
        <span style="font-size: 16px; font-weight: 600; color: #303133;">{{ pageTitle }}</span>
        <div class="user-info">
          <span style="color: #606266;">{{ user.realName || user.username }}</span>
          <el-tag :type="user.role === 1 ? 'danger' : 'success'" size="small">
            {{ user.role === 1 ? '管理员' : '普通用户' }}
          </el-tag>
          <el-button type="danger" size="small" plain @click="logout">退出</el-button>
        </div>
      </div>
      <!-- 页面内容 -->
      <div class="page-content">
        <router-view />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessageBox } from 'element-plus'

const router = useRouter()
const route = useRoute()

// 当前登录用户（从 localStorage 读取）
const user = ref(JSON.parse(localStorage.getItem('user') || '{}'))

// 当前路由路径
const currentPath = computed(() => route.path)

// 页面标题
const pageTitle = computed(() => route.meta.title || '')

// 根据角色动态生成菜单
const allMenuItems = [
  { path: '/home', title: '系统首页', icon: 'HomeFilled', roles: [1, 2] },
  { path: '/room', title: '会议室管理', icon: 'Monitor', roles: [1] },
  { path: '/user', title: '用户管理', icon: 'User', roles: [1] },
  { path: '/booking', title: '预约审核', icon: 'DocumentChecked', roles: [1] },
  { path: '/myBooking', title: '我的预约', icon: 'Calendar', roles: [2] },
  { path: '/notice', title: '公告管理', icon: 'Bell', roles: [1] }
]

const menuItems = computed(() =>
  allMenuItems.filter(item => item.roles.includes(user.value.role))
)

const navigate = (path) => {
  router.push(path)
}

const logout = () => {
  ElMessageBox.confirm('确定要退出系统吗？', '提示', { type: 'warning' }).then(() => {
    localStorage.removeItem('user')
    router.push('/login')
  }).catch(() => {})
}
</script>