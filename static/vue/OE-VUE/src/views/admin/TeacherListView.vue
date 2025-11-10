<template>
  <div class="fullscreen-container">
    <div class="content-wrapper">
      <el-card style="width: 100%;">
      <template #header>
        <div class="card-header">
          <span>教师管理</span>
          <el-button type="primary" @click="handleAdd">添加教师</el-button>
        </div>
      </template>
      <div class="search-bar">
        <el-input v-model="searchQuery" placeholder="请输入教师姓名或工号" prefix-icon="Search" style="width: 300px;" />
        <el-button type="primary" @click="handleSearch">搜索</el-button>
      </div>
      <el-table :data="teachersData" style="width: 100%">
        <el-table-column prop="userId" label="用户ID" width="80"></el-table-column>
        <el-table-column prop="username" label="用户名" width="120"></el-table-column>
        <el-table-column prop="realName" label="真实姓名" width="120"></el-table-column>
        <el-table-column prop="gender" label="性别" width="80"></el-table-column>
        <el-table-column prop="phone" label="手机号" width="150"></el-table-column>
        <el-table-column prop="email" label="邮箱" width="200"></el-table-column>
        <el-table-column prop="teacherNo" label="工号" width="120"></el-table-column>
        <el-table-column prop="title" label="职称" width="100"></el-table-column>
        <el-table-column prop="department" label="部门" width="150"></el-table-column>
        <el-table-column prop="status" label="状态" width="80">
          <template #default="{ row }">
            <el-tag v-if="row.status === 1" type="success">正常</el-tag>
            <el-tag v-else type="danger">禁用</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)"><Edit />编辑</el-button>
            <el-button type="danger" size="small" @click="handleDelete(row.userId)"><Delete />删除</el-button>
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
import { Edit, Delete, Search } from '@element-plus/icons-vue'

const router = useRouter()

// 模拟教师数据
const teachersData = ref([
  { userId: 1, username: 'teacher1', realName: '张三', gender: '男', phone: '13800138001', email: 'zhangsan@example.com', teacherNo: 'T001', title: '教授', department: '计算机系', status: 1, createTime: '2024-01-01 10:00:00' },
  { userId: 2, username: 'teacher2', realName: '李四', gender: '女', phone: '13800138002', email: 'lisi@example.com', teacherNo: 'T002', title: '副教授', department: '数学系', status: 1, createTime: '2024-01-02 10:00:00' },
  { userId: 3, username: 'teacher3', realName: '王五', gender: '男', phone: '13800138003', email: 'wangwu@example.com', teacherNo: 'T003', title: '讲师', department: '英语系', status: 0, createTime: '2024-01-03 10:00:00' },
  { userId: 4, username: 'teacher4', realName: '赵六', gender: '女', phone: '13800138004', email: 'zhaoliu@example.com', teacherNo: 'T004', title: '助教', department: '物理系', status: 1, createTime: '2024-01-04 10:00:00' },
  { userId: 5, username: 'teacher5', realName: '钱七', gender: '男', phone: '13800138005', email: 'qianqi@example.com', teacherNo: 'T005', title: '教授', department: '化学系', status: 1, createTime: '2024-01-05 10:00:00' }
])

const searchQuery = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(teachersData.value.length)

const handleAdd = () => {
  router.push('/admin/teacher/add')
}

const handleEdit = (row: any) => {
  // 编辑功能，实际项目中可以传递参数到编辑页面
  ElMessage.info(`编辑教师：${row.realName}`)
}

const handleDelete = (userId: number) => {
  // 删除功能
  ElMessageBox.confirm('确定要删除该教师吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 实际项目中调用API删除
    teachersData.value = teachersData.value.filter(item => item.userId !== userId)
    total.value = teachersData.value.length
    ElMessage.success('删除成功')
  }).catch(() => {
    // 取消删除
  })
}

const handleSearch = () => {
  // 搜索功能
  ElMessage.info(`搜索：${searchQuery.value}`)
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
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>