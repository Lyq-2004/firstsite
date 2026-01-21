<template>
  <div class="checkin-container">
    <el-card class="checkin-card">
      <template #header>
        <div class="card-header">
          <h2>每日打卡</h2>
        </div>
      </template>
      
      <div class="status-info">
        <el-alert
          :title="hasCheckedIn ? '今日已打卡' : '今日未打卡'"
          :type="hasCheckedIn ? 'success' : 'info'"
          :closable="false"
          show-icon
        />
      </div>

      <el-form :model="checkInForm" label-width="80px" style="margin-top: 20px">
        <el-form-item label="备注">
          <el-input
            v-model="checkInForm.remark"
            type="textarea"
            :rows="4"
            placeholder="请输入打卡备注（可选）"
            :disabled="hasCheckedIn"
          />
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            @click="handleCheckIn"
            :loading="loading"
            :disabled="hasCheckedIn"
            size="large"
            style="width: 100%"
          >
            {{ hasCheckedIn ? '今日已打卡' : '立即打卡' }}
          </el-button>
        </el-form-item>
      </el-form>

      <div class="quick-actions" style="margin-top: 20px">
        <el-button @click="$router.push('/history')">查看打卡历史</el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import api from '../utils/api'

export default {
  name: 'CheckIn',
  setup() {
    const loading = ref(false)
    const hasCheckedIn = ref(false)

    const checkInForm = reactive({
      remark: ''
    })

    const checkTodayStatus = async () => {
      try {
        const response = await api.get('/checkin/today')
        if (response.code === 200) {
          hasCheckedIn.value = response.data.hasCheckedIn
        }
      } catch (error) {
        console.error('获取打卡状态失败', error)
      }
    }

    const handleCheckIn = async () => {
      loading.value = true
      try {
        const params = checkInForm.remark ? { remark: checkInForm.remark } : {}
        const response = await api.post('/checkin', null, { params })
        if (response.code === 200) {
          ElMessage.success('打卡成功！')
          hasCheckedIn.value = true
          checkInForm.remark = ''
        } else {
          ElMessage.error(response.message || '打卡失败')
        }
      } catch (error) {
        ElMessage.error(error.response?.data?.message || '打卡失败，请检查网络连接')
      } finally {
        loading.value = false
      }
    }

    onMounted(() => {
      checkTodayStatus()
    })

    return {
      checkInForm,
      loading,
      hasCheckedIn,
      handleCheckIn
    }
  }
}
</script>

<style scoped>
.checkin-container {
  display: flex;
  justify-content: center;
  padding: 20px;
}

.checkin-card {
  width: 100%;
  max-width: 600px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

.card-header {
  text-align: center;
}

.card-header h2 {
  color: #667eea;
  margin: 0;
}

.status-info {
  margin-bottom: 20px;
}

.quick-actions {
  text-align: center;
}
</style>


