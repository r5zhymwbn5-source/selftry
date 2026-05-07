import request from './request'

/** 查询所有预约（管理员） */
export function getBookingList() {
  return request.get('/booking/list')
}

/** 查询我的预约（普通用户） */
export function getMyBookingList(userId) {
  return request.get('/booking/myList', { params: { userId } })
}

/** 提交预约 */
export function addBooking(data) {
  return request.post('/booking/add', data)
}

/** 审核预约 */
export function approveBooking(id, status, adminComment) {
  return request.put(`/booking/approve/${id}`, null, { params: { status, adminComment } })
}

/** 取消预约 */
export function cancelBooking(id) {
  return request.put(`/booking/cancel/${id}`)
}