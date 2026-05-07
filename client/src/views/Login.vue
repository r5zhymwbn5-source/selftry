<template>
  <div class="login-container">
    <div class="login-card">
      <h2>{{ isLogin ? 'java1234会议室预约管理系统' : '注册新账号' }}</h2>
      <el-form :model="form" :rules="rules" ref="formRef" size="large">
        <el-form-item prop="username">
          <el-input v-model="form.username" placeholder="请输入用户名" prefix-icon="User" />
        </el-form-item>
        <el-form-item prop="password">
          <el-input v-model="form.password" type="password" placeholder="请输入密码" prefix-icon="Lock" show-password />
        </el-form-item>
        <el-form-item v-if="!isLogin" prop="realName">
          <el-input v-model="form.realName" placeholder="请输入真实姓名" prefix-icon="UserFilled" />
        </el-form-item>
        <el-form-item v-if="!isLogin" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" prefix-icon="Phone" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width: 100%;" @click="handleSubmit" :loading="loading">
            {{ isLogin ? '登 录' : '注 册' }}
          </el-button>
        </el-form-item>
      </el-form>
      <div style="text-align: center;">
        <el-link type="primary" @click="isLogin = !isLogin">
          {{ isLogin ? '还没有账号？点击注册' : '已有账号？点击登录' }}
        </el-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { login, register } from '../api/user'

const router = useRouter()
const formRef = ref(null)
const loading = ref(false)
const isLogin = ref(true)

const form = reactive({
  username: '',
  password: '',
  realName: '',
  phone: ''
})

const rules = {
  username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
  password: [{ required: true, message: '请输入密码', trigger: 'blur' }],
  realName: [{ required: true, message: '请输入真实姓名', trigger: 'blur' }],
  phone: [{ required: true, message: '请输入手机号', trigger: 'blur' }]
}

const handleSubmit = async () => {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  loading.value = true
  try {
    if (isLogin.value) {
      // 登录
      const res = await login({ username: form.username, password: form.password })
      const user = res.data
      localStorage.setItem('user', JSON.stringify(user))
      ElMessage.success('登录成功，欢迎回来！')
      router.push('/home')
    } else {
      // 注册
      await register({ username: form.username, password: form.password, realName: form.realName, phone: form.phone })
      ElMessage.success('注册成功，请登录')
      isLogin.value = true
    }
  } catch (e) {
    // 错误已在拦截器中处理
  } finally {
    loading.value = false
  }
}
</script>