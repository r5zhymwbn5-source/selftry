import request from './request'

/** 查询所有公告 */
export function getNoticeList() {
  return request.get('/notice/list')
}

/** 新增公告 */
export function addNotice(data) {
  return request.post('/notice/add', data)
}

/** 更新公告 */
export function updateNotice(data) {
  return request.put('/notice/update', data)
}

/** 删除公告 */
export function deleteNotice(id) {
  return request.delete(`/notice/${id}`)
}