<template>
  <div class="history-container">
    <el-card class="history-card">
      <template #header>
        <div class="card-header">
          <div class="header-left">
            <el-button type="text" @click="goBack" class="back-button">
              <el-icon><ArrowLeft /></el-icon> 返回
            </el-button>
          </div>
          <h2>打卡历史</h2>
        </div>
      </template>

      <div class="filter-section" style="margin-bottom: 20px">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          range-separator="至"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
          format="YYYY-MM-DD"
          value-format="YYYY-MM-DD"
          @change="handleDateChange"
        />
        <el-button @click="loadHistory" style="margin-left: 10px">查询</el-button>
        <el-button @click="resetFilter">重置</el-button>
      </div>

      <el-table :data="checkInList" style="width: 100%" v-loading="loading">
        <el-table-column prop="checkDate" label="打卡日期" width="180" />
        <el-table-column prop="checkTime" label="打卡时间" width="200">
          <template #default="scope">
            {{ formatDateTime(scope.row.checkTime) }}
          </template>
        </el-table-column>
        <el-table-column prop="remark" label="备注" />
        <el-table-column prop="pictureUrl" label="照片" width="200">
          <template #default="scope">
            <div v-if="scope.row.pictureUrl" class="image-cell">
              <el-image
                :src="scope.row.pictureUrl"
                :preview-src-list="[scope.row.pictureUrl]"
                fit="cover"
                style="width: 100px; height: 100px; cursor: pointer;"
                :preview-teleported="true"
              />
            </div>
            <span v-else style="color: #909399;">无照片</span>
          </template>
        </el-table-column>
      </el-table>

      <div v-if="checkInList.length === 0 && !loading" class="empty-state">
        <el-empty description="暂无打卡记录" />
      </div>
    </el-card>
  </div>
</template>

<script>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ArrowLeft } from '@element-plus/icons-vue'
import api from '../utils/api'

export default {
  name: 'History',
  setup() {
    const router = useRouter()
    const loading = ref(false)
    const checkInList = ref([])
    const dateRange = ref(null)

    const goBack = () => {
      router.push('/checkin-function')
    }

    const formatDateTime = (dateTime) => {
      if (!dateTime) return '-'
      return new Date(dateTime).toLocaleString('zh-CN')
    }

    const loadHistory = async () => {
      loading.value = true
      try {
        const params = {}
        if (dateRange.value && dateRange.value.length === 2) {
          params.startDate = dateRange.value[0]
          params.endDate = dateRange.value[1]
        }
        const response = await api.get('/checkin/list', { params })
        if (response.code === 200) {
          checkInList.value = response.data || []
        } else {
          ElMessage.error(response.message || '获取打卡历史失败')
        }
      } catch (error) {
        ElMessage.error(error.response?.data?.message || '获取打卡历史失败')
      } finally {
        loading.value = false
      }
    }

    const handleDateChange = () => {
      loadHistory()
    }

    const resetFilter = () => {
      dateRange.value = null
      loadHistory()
    }

    onMounted(() => {
      loadHistory()
    })

    return {
      loading,
      checkInList,
      dateRange,
      formatDateTime,
      loadHistory,
      handleDateChange,
      resetFilter,
      goBack,
      ArrowLeft
    }
  }
}
</script>

<style scoped>
.history-container {
  display: flex;
  justify-content: center;
  padding: 20px;
}

.history-card {
  width: 100%;
  max-width: 1000px;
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

.filter-section {
  display: flex;
  align-items: center;
}

.empty-state {
  margin-top: 40px;
}

.image-cell {
  display: flex;
  justify-content: center;
  align-items: center;
}
</style>



