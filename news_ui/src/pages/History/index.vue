<template>
  <div class="container">
    <div class="header">
      <h2>📖 浏览记录</h2>
      <el-button type="danger" @click="clearAll" :disabled="totalSize === 0">
        🗑️ 清空记录
      </el-button>
    </div>
    
    <div class="listItem">
      <!-- 加载状态 -->
      <div v-if="loading" class="loading-container">
        <el-icon class="is-loading"><Loading /></el-icon>
        <p>正在加载浏览记录...</p>
      </div>
      
      <!-- 空状态 -->
      <div v-else-if="totalSize === 0" class="empty-container">
        <el-icon size="60"><Document /></el-icon>
        <p class="empty-title">暂无浏览记录</p>
        <p class="empty-desc">去浏览一些新闻吧~</p>
      </div>
      
      <!-- 浏览记录列表 -->
      <div v-else>
        <div class="containerItem" v-for="item in rows" :key="item.hid">
          <div>
            <span class="text">{{ item.title }}</span>
          </div>
          <div class="detail">
            <span>{{ getTypeName(item.type) }}</span>
            <span>{{ item.viewTime }}</span>
          </div>
          <div class="actions">
            <el-button @click="toDetail(item.hid)" size="small"
              style="background: #198754; margin-left: 15px; color: #bbd3dc">查看全文</el-button>
            <el-button @click="deleteItem(item.hid, item.title)" size="small" type="danger"
              style="margin-left: 10px">删除</el-button>
          </div>
        </div>
        
        <!-- 分页器 -->
        <div style="margin-top: 20px">
          <el-pagination 
            v-model:current-page="pageNum"
            v-model:page-size="pageSize" 
            @size-change="load"
            @current-change="load"
            :page-sizes="[5,7,10]" 
            background
            layout="prev, pager, next , ->, sizes, total" 
            :total="totalSize" />
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { defineComponent } from 'vue'
export default defineComponent({ name: 'History' })
</script>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { getBrowseList, clearBrowse, deleteBrowseItem } from '../../api/index'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Loading, Document } from '@element-plus/icons-vue'

const router = useRouter()
const rows = ref([])
const pageNum = ref(1)
const pageSize = ref(5)  // 与新闻列表页面保持一致
const totalSize = ref(0)
const loading = ref(false)

// 新闻类型映射 - 与新闻列表页面保持一致
const getTypeName = (type) => {
  const typeMap = {
    1: "新闻",
    2: "体育", 
    3: "娱乐",
    4: "科技",
    5: "军事"
  }
  return typeMap[type] || "其他"
}

const load = async () => {
  loading.value = true
  try {
    console.log('开始加载浏览记录...')
    console.log('请求参数:', { pageNum: pageNum.value, pageSize: pageSize.value })
    
    const data = await getBrowseList(pageNum.value, pageSize.value)
    console.log('浏览记录API响应:', data)
    
    // 检查数据结构
    console.log('数据类型:', typeof data)
    console.log('数据内容:', JSON.stringify(data, null, 2))
    
    if (data && data.pageInfo) {
      rows.value = data.pageInfo.pageData || []
      pageNum.value = data.pageInfo.pageNum || 1
      pageSize.value = data.pageInfo.pageSize || 10
      totalSize.value = data.pageInfo.totalSize || 0
      console.log('浏览记录数据:', rows.value)
      console.log('总记录数:', totalSize.value)
    } else if (data && Array.isArray(data)) {
      // 如果直接返回数组
      rows.value = data
      totalSize.value = data.length
      console.log('直接数组数据:', rows.value)
    } else {
      console.log('浏览记录数据为空或格式不正确')
      console.log('原始响应数据:', data)
      rows.value = []
      totalSize.value = 0
    }
  } catch (error) {
    console.error('加载浏览记录失败:', error)
    console.error('错误详情:', error.response || error.message)
    ElMessage.error('加载浏览记录失败，请稍后重试')
    rows.value = []
    totalSize.value = 0
  } finally {
    loading.value = false
  }
}

const toDetail = (hid) => {
  router.push({ name: 'Detail', query: { hid } })
}

const clearAll = async () => {
  try {
    await ElMessageBox.confirm('确定清空所有浏览记录吗？此操作不可恢复！', '警告', { 
      type: 'warning',
      confirmButtonText: '确定清空',
      cancelButtonText: '取消'
    })
    
    await clearBrowse()
    ElMessage.success('浏览记录已清空')
    await load() // 重新加载数据
  } catch (error) {
    if (error !== 'cancel') {
      console.error('清空浏览记录失败:', error)
      ElMessage.error('清空失败，请稍后重试')
    }
  }
}

const deleteItem = async (hid, title) => {
  try {
    await ElMessageBox.confirm(`确定删除浏览记录"${title}"吗？`, '确认删除', { 
      type: 'warning',
      confirmButtonText: '确定删除',
      cancelButtonText: '取消'
    })
    
    await deleteBrowseItem(hid)
    ElMessage.success('浏览记录已删除')
    await load() // 重新加载数据
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除浏览记录失败:', error)
      ElMessage.error('删除失败，请稍后重试')
    }
  }
}

onMounted(() => {
  // 检查用户登录状态
  const token = localStorage.getItem('vue_admin_template_token')
  console.log('用户token:', token)
  
  if (!token) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }
  
  load()
})
</script>

<style lang="less" scoped>
.container {
  width: 1200px;
  margin: 0 auto;
  display: flex;
  flex-direction: column;
  align-items: center;

  // 头部样式
  .header {
    width: 600px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    margin-bottom: 20px;
    
    h2 {
      color: #353a3f;
      margin: 0;
    }
  }

  // 列表样式
  .listItem {
    .containerItem {
      margin-top: 20px;
      border-radius: 10px;
      border: 2px solid #ebebeb;
      width: 600px;
      height: 120px;
      background-color: #f8f9fa;

      div {
        margin-top: 10px;
      }

      .text {
        margin-left: 15px;
        color: #353a3f;
        font-weight: 500;
        font-size: 16px;
      }

      .detail {
        span {
          margin-left: 15px;
          color: #8b778a;
          font-size: 14px;
        }
      }

      .actions {
        display: flex;
        align-items: center;
        margin-top: 10px;
      }
    }
    
    // 加载状态样式
    .loading-container {
      text-align: center;
      padding: 40px;
      color: #666;
      
      p {
        margin-top: 10px;
        color: #999;
      }
    }
    
    // 空状态样式
    .empty-container {
      text-align: center;
      padding: 60px;
      color: #999;
      
      .empty-title {
        margin-top: 16px;
        font-size: 16px;
        color: #666;
      }
      
      .empty-desc {
        margin-top: 8px;
        font-size: 14px;
        color: #999;
      }
    }
  }
}
</style>


