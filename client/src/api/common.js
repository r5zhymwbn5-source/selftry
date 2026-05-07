import request from './request'

/** 上传文件，返回文件访问 URL */
export function uploadFile(file) {
  const formData = new FormData()
  formData.append('file', file)
  return request.post('/file/upload', formData, {
    headers: { 'Content-Type': 'multipart/form-data' }
  })
}

/** 获取首页统计数据 */
export function getStatistics() {
  return request.get('/statistics/home')
}