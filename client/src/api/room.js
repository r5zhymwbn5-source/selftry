import request from './request'

/** 查询所有会议室 */
export function getRoomList() {
  return request.get('/room/list')
}

/** 新增会议室 */
export function addRoom(data) {
  return request.post('/room/add', data)
}

/** 更新会议室 */
export function updateRoom(data) {
  return request.put('/room/update', data)
}

/** 删除会议室 */
export function deleteRoom(id) {
  return request.delete(`/room/${id}`)
}