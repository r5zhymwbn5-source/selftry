import { createRouter, createWebHashHistory } from 'vue-router'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue')
  },
  {
    path: '/',
    component: () => import('../views/Layout.vue'),
    redirect: '/home',
    children: [
      {
        path: '/home',
        name: 'Home',
        component: () => import('../views/Home.vue'),
        meta: { title: '系统首页' }
      },
      {
        path: '/user',
        name: 'UserManage',
        component: () => import('../views/UserManage.vue'),
        meta: { title: '用户管理' }
      },
      {
        path: '/room',
        name: 'RoomManage',
        component: () => import('../views/RoomManage.vue'),
        meta: { title: '会议室管理' }
      },
      {
        path: '/booking',
        name: 'BookingManage',
        component: () => import('../views/BookingManage.vue'),
        meta: { title: '预约审核' }
      },
      {
        path: '/myBooking',
        name: 'MyBooking',
        component: () => import('../views/MyBooking.vue'),
        meta: { title: '我的预约' }
      },
      {
        path: '/notice',
        name: 'NoticeManage',
        component: () => import('../views/NoticeManage.vue'),
        meta: { title: '公告管理' }
      }
    ]
  }
]

const router = createRouter({
  history: createWebHashHistory(),
  routes
})

// 路由守卫：未登录时跳转到登录页
router.beforeEach((to, from, next) => {
  const user = localStorage.getItem('user')
  if (to.path !== '/login' && !user) {
    next('/login')
  } else {
    next()
  }
})

export default router