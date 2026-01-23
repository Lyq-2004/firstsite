<template>
  <div class="checkin-container">
    <el-card class="checkin-card">
      <template #header>
        <div class="card-header">
          <div class="header-left">
            <el-button type="text" @click="goBack" class="back-button">
              <el-icon><ArrowLeft /></el-icon> 返回
            </el-button>
          </div>
          <h2>打卡功能</h2>
        </div>
      </template>
      
      <div class="status-info" v-if="false">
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
          />
        </el-form-item>
        <el-form-item label="照片">
          <el-upload
            class="upload-demo"
            :http-request="customUpload"
            :on-remove="handleRemove"
            :before-upload="beforeUpload"
            :file-list="fileList"
            :limit="1"
            list-type="picture"
            accept="image/*"
          >
            <el-button type="primary">选择图片</el-button>
            <template #tip>
              <div class="el-upload__tip">
                只能上传jpg/png文件，且不超过5MB
              </div>
            </template>
          </el-upload>
          <div v-if="imagePreview" class="image-preview" style="margin-top: 10px">
            <img :src="imagePreview" alt="预览" style="max-width: 200px; max-height: 200px; border-radius: 4px;" />
          </div>
        </el-form-item>
        <el-form-item>
          <el-button
            type="primary"
            @click="handleCheckIn"
            :loading="loading"
            size="large"
            style="width: 100%"
          >
            立即打卡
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
import { ref, reactive, onMounted, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import { ArrowLeft } from '@element-plus/icons-vue'
import api from '../utils/api'
import { useAuthStore } from '../stores/auth'

export default {
  name: 'CheckIn',
  setup() {
    const router = useRouter()
    const loading = ref(false)
    const hasCheckedIn = ref(false)
    const authStore = useAuthStore()
    const fileList = ref([])
    const imagePreview = ref('')
    const uploadedImageUrl = ref('')

    const checkInForm = reactive({
      remark: '',
      pictureUrl: ''
    })

    const beforeUpload = (file) => {
      const isImage = file.type.startsWith('image/')
      const isLt5M = file.size / 1024 / 1024 < 5

      if (!isImage) {
        ElMessage.error('只能上传图片文件!')
        return false
      }
      if (!isLt5M) {
        ElMessage.error('图片大小不能超过5MB!')
        return false
      }
      return true
    }

    const customUpload = async (options) => {
      const formData = new FormData()
      formData.append('file', options.file)
      
      try {
        const response = await api.post('/upload/image', formData, {
          headers: {
            'Content-Type': 'multipart/form-data'
          }
        })
        
        if (response.code === 200) {
          uploadedImageUrl.value = response.data
          checkInForm.pictureUrl = response.data
          imagePreview.value = response.data
          fileList.value = [{
            name: options.file.name,
            url: response.data
          }]
          ElMessage.success('图片上传成功')
        } else {
          ElMessage.error(response.message || '图片上传失败')
        }
      } catch (error) {
        ElMessage.error(error.response?.data?.message || '图片上传失败，请重试')
        console.error('Upload error:', error)
      }
    }

    const handleRemove = () => {
      uploadedImageUrl.value = ''
      checkInForm.pictureUrl = ''
      imagePreview.value = ''
      fileList.value = []
    }

    const goBack = () => {
      router.push('/checkin-function')
    }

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
        const params = {}
        if (checkInForm.remark) {
          params.remark = checkInForm.remark
        }
        if (checkInForm.pictureUrl) {
          params.pictureUrl = checkInForm.pictureUrl
        }
        const response = await api.post('/checkin', null, { params })
        if (response.code === 200) {
          ElMessage.success('打卡成功！')
          checkInForm.remark = ''
          checkInForm.pictureUrl = ''
          uploadedImageUrl.value = ''
          imagePreview.value = ''
          fileList.value = []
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
      handleCheckIn,
      fileList,
      imagePreview,
      beforeUpload,
      customUpload,
      handleRemove,
      goBack,
      ArrowLeft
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

.status-info {
  margin-bottom: 20px;
}

.quick-actions {
  text-align: center;
}

.image-preview {
  margin-top: 10px;
}

.image-preview img {
  border: 1px solid #dcdfe6;
  padding: 4px;
}
</style>



