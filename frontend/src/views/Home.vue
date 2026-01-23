<template>
  <div class="home-container">
    <el-card class="home-card">
      <template #header>
        <div class="card-header">
          <h2>个人系统</h2>
        </div>
      </template>
      
      <div class="welcome-content">
        <div class="welcome-icon">
          <el-icon :size="80" color="#667eea">
            <User />
          </el-icon>
        </div>
        <p class="welcome-text">欢迎回来, <span class="username">{{ username }}</span>！</p>
        <p class="welcome-subtitle">功能集</p>
      </div>

      <div class="action-section">
        <el-button 
          type="primary" 
          size="large" 
          class="main-action-button" 
          @click="goToCheckInFunction"
          :icon="Menu"
        >
          打卡功能
        </el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
import { computed } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../stores/auth'
import { User, Menu } from '@element-plus/icons-vue'

export default {
  name: 'Home',
  components: {
    User
  },
  setup() {
    const router = useRouter()
    const authStore = useAuthStore()

    const username = computed(() => authStore.username)

    const goToCheckInFunction = () => {
      router.push('/checkin-function')
    }

    return {
      username,
      goToCheckInFunction,
      Menu
    }
  }
}
</script>

<style scoped>
.home-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: calc(100vh - 60px);
  padding: 20px;
}

.home-card {
  width: 100%;
  max-width: 800px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

.card-header {
  text-align: center;
}

.card-header h2 {
  color: #667eea;
  margin: 0;
}

.welcome-content {
  text-align: center;
  padding: 40px 20px;
}

.welcome-icon {
  margin-bottom: 20px;
  animation: float 3s ease-in-out infinite;
}

@keyframes float {
  0%, 100% {
    transform: translateY(0px);
  }
  50% {
    transform: translateY(-10px);
  }
}

.welcome-text {
  font-size: 24px;
  color: #333;
  margin: 10px 0;
  font-weight: 500;
}

.username {
  color: #667eea;
  font-weight: 600;
}

.welcome-subtitle {
  font-size: 16px;
  color: #909399;
  margin: 10px 0 40px 0;
}

.action-section {
  display: flex;
  justify-content: center;
  align-items: center;
  margin-top: 50px;
  padding: 0 20px;
}

.main-action-button {
  font-size: 20px;
  padding: 18px 60px;
  font-weight: 600;
  border-radius: 12px;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(102, 126, 234, 0.3);
}

.main-action-button:hover {
  transform: translateY(-3px);
  box-shadow: 0 8px 25px rgba(102, 126, 234, 0.4);
}
</style>

