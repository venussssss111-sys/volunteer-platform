import { defineStore } from 'pinia'
import { login as apiLogin, logout as apiLogout } from '../api/auth'
import { getMe } from '../api/user'

export const useUserStore = defineStore('user', {
  state: () => ({
    token: localStorage.getItem('accessToken') || '',
    user: null
  }),
  actions: {
    async login(form) {
      const data = await apiLogin(form)
      this.token = data.accessToken
      this.user = data.user
      localStorage.setItem('accessToken', data.accessToken)
      localStorage.setItem('refreshToken', data.refreshToken)
      return data
    },
    async fetchMe() {
      this.user = await getMe()
      return this.user
    },
    async logout() {
      try { await apiLogout() } catch (e) {}
      this.token = ''
      this.user = null
      localStorage.removeItem('accessToken')
      localStorage.removeItem('refreshToken')
    }
  }
})
