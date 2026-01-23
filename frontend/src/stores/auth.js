import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import api from '../utils/api'

export const useAuthStore = defineStore('auth', () => {
  const token = ref(localStorage.getItem('token') || '')
  const username = ref(localStorage.getItem('username') || '')
  const userId = ref(localStorage.getItem('userId') || '')

  const isAuthenticated = computed(() => !!token.value)

  function setAuth(userToken, userUsername, userUserId) {
    token.value = userToken
    username.value = userUsername
    userId.value = userUserId
    localStorage.setItem('token', userToken)
    localStorage.setItem('username', userUsername)
    localStorage.setItem('userId', userUserId)
    api.defaults.headers.common['Authorization'] = `Bearer ${userToken}`
  }

  function logout() {
    token.value = ''
    username.value = ''
    userId.value = ''
    localStorage.removeItem('token')
    localStorage.removeItem('username')
    localStorage.removeItem('userId')
    delete api.defaults.headers.common['Authorization']
  }

  // 初始化时设置axios header
  if (token.value) {
    api.defaults.headers.common['Authorization'] = `Bearer ${token.value}`
  }

  return {
    token,
    username,
    userId,
    isAuthenticated,
    setAuth,
    logout
  }
})



