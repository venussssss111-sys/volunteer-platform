import request from '../utils/request'
export const register = data => request.post('/auth/register', data)
export const login = data => request.post('/auth/login', data)
export const logout = () => request.post('/auth/logout')
export const refresh = data => request.post('/auth/refresh', data)
