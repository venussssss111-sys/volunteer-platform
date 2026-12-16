import request from '../utils/request'
export const getMe = () => request.get('/user/me')
