<template>
  <div class="fullscreen-container">
    <div class="content-wrapper">
      <el-card style="width: 100%;">
      <template #header>
        <div class="card-header">
          <span>考试管理</span>
          <el-button type="primary" @click="handleCreate">创建考试</el-button>
        </div>
      </template>
      <div class="search-bar">
        <el-input v-model="searchQuery" placeholder="请输入考试名称" prefix-icon="Search" style="width: 400px;" />
        <el-select v-model="statusFilter" placeholder="选择状态" style="width: 200px; margin-left: 10px;">
          <el-option label="全部状态" value=""></el-option>
          <el-option label="未开始" value="1"></el-option>
          <el-option label="进行中" value="2"></el-option>
          <el-option label="已结束" value="3"></el-option>
        </el-select>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
      </div>
      <el-table :data="examsData" style="width: 100%">
        <el-table-column prop="examId" label="考试ID" width="80"></el-table-column>
        <el-table-column prop="examName" label="考试名称"></el-table-column>
        <el-table-column prop="courseName" label="所属课程" width="120"></el-table-column>
        <el-table-column prop="totalScore" label="总分" width="80"></el-table-column>
        <el-table-column prop="duration" label="考试时长(分钟)" width="150"></el-table-column>
        <el-table-column prop="startTime" label="开始时间" width="180"></el-table-column>
        <el-table-column prop="endTime" label="结束时间" width="180"></el-table-column>
        <el-table-column prop="status" label="状态" width="100">
          <template #default="{ row }">
            <el-tag v-if="row.status === '未开始'" type="info">未开始</el-tag>
            <el-tag v-else-if="row.status === '进行中'" type="success">进行中</el-tag>
            <el-tag v-else type="danger">已结束</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200">
          <template #default="{ row }">
            <el-button size="small" @click="handleView(row)">查看详情</el-button>
            <el-button type="primary" size="small" @click="handleEdit(row)">编辑考试</el-button>
            <el-button type="danger" size="small" @click="handleDelete(row.examId)">删除考试</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div class="pagination">
        <el-pagination
          v-model:current-page="currentPage"
          v-model:page-size="pageSize"
          :page-sizes="[10, 20, 50, 100]"
          layout="total, sizes, prev, pager, next, jumper"
          :total="total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Search } from '@element-plus/icons-vue'

const router = useRouter()

// 模拟考试数据
const examsData = ref([
  { examId: 1, examName: '高等数学期中考试', courseName: '高等数学', totalScore: 100, duration: 90, startTime: '2024-10-20 09:00:00', endTime: '2024-10-20 10:30:00', status: '未开始' },
  { examId: 2, examName: '线性代数单元测试', courseName: '线性代数', totalScore: 50, duration: 60, startTime: '2024-10-15 14:00:00', endTime: '2024-10-15 15:00:00', status: '已结束' },
  { examId: 3, examName: '概率论基础测验', courseName: '概率论', totalScore: 80, duration: 75, startTime: '2024-10-18 10:00:00', endTime: '2024-10-18 11:15:00', status: '进行中' }
])

const searchQuery = ref('')
const statusFilter = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(examsData.value.length)

const handleCreate = () => {
  router.push('/teacher/exam/create')
}

const handleView = (row: any) => {
  // 查看详情功能
  ElMessage.info(`查看考试详情：${row.examName}`)
}

const handleEdit = (row: any) => {
  // 编辑功能
  ElMessage.info(`编辑考试：${row.examName}`)
}

const handleDelete = (examId: number) => {
  // 删除功能
  ElMessageBox.confirm('确定要删除该考试吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    examsData.value = examsData.value.filter(item => item.examId !== examId)
    total.value = examsData.value.length
    ElMessage.success('删除成功')
  }).catch(() => {
    // 取消删除
  })
}

const handleSearch = () => {
  // 搜索功能
  ElMessage.info(`搜索：${searchQuery.value}，状态：${statusFilter.value}`)
}

const handleSizeChange = (size: number) => {
  pageSize.value = size
}

const handleCurrentChange = (current: number) => {
  currentPage.value = current
}
</script>

<style scoped>
.fullscreen-container {
  display: flex;
  justify-content: center;
  align-items: center;
  width: 100vw;
  height: 100vh;
  background-color: #f5f5f5;
  padding: 0;
  margin: 0;
  box-sizing: border-box;
  position: fixed;
  left: 0;
  top: 0;
  right: 0;
  bottom: 0;
  z-index: 1;
  overflow: hidden;
}

.content-wrapper {
  width: 100%;
  height: 100%;
  padding: 20px;
  overflow-y: auto;
  display: flex;
  flex-direction: column;
  box-sizing: border-box;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 18px;
  font-weight: bold;
}

.search-bar {
  margin-bottom: 20px;
  display: flex;
  gap: 10px;
  align-items: center;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>