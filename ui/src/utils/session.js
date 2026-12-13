import axios from 'axios'
import router from '@/router'

export const handleLogout = async () => {
    try {
        await axios.post('/api/auth/logout', {}, { withCredentials: true })
    } catch (error) {
        console.warn('Logout request failed:', error?.message || error)
    } finally {
        sessionStorage.removeItem('loginInfo')
        await router.push({ name: 'login' })
    }
}

export const forceLogoutOnExpiredSession = async (message = 'Session Expired. Please Login Again') => {
  sessionStorage.clear()
  localStorage.removeItem('loginInfo')
  localStorage.removeItem('userMenu')

  try {
    await axios.post('/api/auth/logout', {}, { withCredentials: true })
  } catch (_) {
    // Session may already be expired/invalidated on server
  }
  await router.replace({ name: 'login' })
}
