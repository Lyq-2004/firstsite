<template>
  <div class="function-container">
    <el-card class="function-card">
      <template #header>
        <div class="card-header">
          <div class="header-left">
            <el-button type="text" @click="goBack" class="back-button">
              <el-icon><ArrowLeft /></el-icon> 返回
            </el-button>
          </div>
          <h2>功能集</h2>
        </div>
      </template>
      
      <div class="function-grid">
        <el-card class="function-item checkin-card" shadow="hover" @click="goToCheckIn">
          <div class="function-icon">
            <el-icon :size="60" color="#409EFF">
              <Calendar />
            </el-icon>
          </div>
          <h3>打卡功能</h3>
          <p class="function-description">记录你的打卡经历，支持上传照片</p>
          <el-button 
            type="primary" 
            size="large" 
            class="action-button" 
            @click.stop="goToCheckIn"
            :icon="Calendar"
          >
            立即打卡
          </el-button>
        </el-card>

        <el-card class="function-item history-card" shadow="hover" @click="goToHistory">
          <div class="function-icon">
            <el-icon :size="60" color="#67C23A">
              <Document />
            </el-icon>
          </div>
          <h3>打卡历史</h3>
          <p class="function-description">查看所有历史打卡记录</p>
          <el-button 
            type="success" 
            size="large" 
            class="action-button" 
            @click.stop="goToHistory"
            :icon="Document"
          >
            查看历史
          </el-button>
        </el-card>
      </div>
    </el-card>
  </div>
</template>

<script>
import { useRouter } from 'vue-router'
import { ArrowLeft, Calendar, Document } from '@element-plus/icons-vue'

export default {
  name: 'CheckInFunction',
  components: {
    ArrowLeft
  },
  setup() {
    const router = useRouter()

    const goBack = () => {
      router.push('/home')
    }

    const goToCheckIn = () => {
      router.push('/checkin')
    }

    const goToHistory = () => {
      router.push('/history')
    }

    return {
      goBack,
      goToCheckIn,
      goToHistory,
      ArrowLeft,
      Calendar,
      Document
    }
  }
}
</script>

<style scoped>
.function-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: calc(100vh - 60px);
  padding: 20px;
}

.function-card {
  width: 100%;
  max-width: 900px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

.card-header {
  text-align: center;
  position: relative;
}

.header-left {
  position: absolute;
  left: 0;
  top: 50%;
  transform: translateY(-50%);
}

.back-button {
  color: #667eea;
  font-size: 14px;
  padding: 0;
}

.back-button:hover {
  color: #764ba2;
}

.card-header h2 {
  color: #667eea;
  margin: 0;
}

.function-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
  margin-top: 30px;
}

.function-item {
  transition: all 0.3s ease;
  text-align: center;
  padding: 40px 30px;
  border-radius: 12px;
  position: relative;
  overflow: hidden;
  cursor: pointer;
}

.function-item::before {
  content: '';
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 4px;
  background: linear-gradient(90deg, #667eea, #764ba2);
  transform: scaleX(0);
  transition: transform 0.3s ease;
}

.function-item:hover {
  transform: translateY(-8px);
  box-shadow: 0 12px 30px rgba(102, 126, 234, 0.25);
}

.function-item:hover::before {
  transform: scaleX(1);
}

.checkin-card:hover {
  border-color: #409EFF;
}

.history-card:hover {
  border-color: #67C23A;
}

.function-icon {
  margin-bottom: 20px;
  transition: transform 0.3s ease;
}

.function-item:hover .function-icon {
  transform: scale(1.1);
}

.function-item h3 {
  color: #333;
  margin: 15px 0;
  font-size: 22px;
  font-weight: 600;
}

.function-description {
  color: #909399;
  margin: 15px 0 25px 0;
  font-size: 14px;
  line-height: 1.6;
  min-height: 40px;
}

.action-button {
  width: 100%;
  font-size: 16px;
  padding: 14px 0;
  font-weight: 500;
  border-radius: 8px;
  transition: all 0.3s ease;
}

.action-button:hover {
  transform: scale(1.05);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
}
</style>
