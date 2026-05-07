import request from './request'

/** 用户登录 */
export function login(data) {
  return request.post('/user/login', data)
}

/** 用户注册 */
export function register(data) {
  return request.post('/user/register', data)
}

/** 查询所有用户 */
export function getUserList() {
  return request.get('/user/list')
}

/** 更新用户 */
export function updateUser(data) {
  return request.put('/user/update', data)
}

/** 删除用户 */
export function deleteUser(id) {
  return request.delete(`/user/${id}`)
}

/** 重置用户密码 */
export function resetPassword(id) {
  return request.put(`/user/resetPassword/${id}`)
}