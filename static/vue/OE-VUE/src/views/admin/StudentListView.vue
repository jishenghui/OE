<template>
  <div class="fullscreen-container">
    <div class="content-wrapper">
      <el-card style="width: 100%;">
      <template #header>
        <div class="card-header">
          <span>学生管理</span>
          <el-button type="primary" @click="handleAdd">添加学生</el-button>
        </div>
      </template>
      <div class="search-bar">
        <el-input v-model="searchQuery" placeholder="请输入学生姓名或学号" prefix-icon="Search" style="width: 300px;" />
        <el-select v-model="classFilter" placeholder="选择班级" style="width: 200px; margin-left: 10px;">
          <el-option label="全部班级" value=""></el-option>
          <el-option label="计算机一班" value="1"></el-option>
          <el-option label="计算机二班" value="2"></el-option>
          <el-option label="数学一班" value="3"></el-option>
        </el-select>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
      </div>
      <el-table :data="studentsData" style="width: 100%">
        <el-table-column prop="userId" label="用户ID" width="80"></el-table-column>
        <el-table-column prop="username" label="用户名" width="120"></el-table-column>
        <el-table-column prop="realName" label="真实姓名" width="120"></el-table-column>
        <el-table-column prop="gender" label="性别" width="80"></el-table-column>
        <el-table-column prop="studentNo" label="学号" width="120"></el-table-column>
        <el-table-column prop="className" label="班级" width="120"></el-table-column>
        <el-table-column prop="phone" label="手机号" width="150"></el-table-column>
        <el-table-column prop="email" label="邮箱" width="200"></el-table-column>
        <el-table-column prop="enrollmentDate" label="入学日期" width="120"></el-table-column>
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

// 模拟学生数据
const studentsData = ref([
  { userId: 101, username: 'student1', realName: '小明', gender: '男', studentNo: 'S2024001', className: '计算机一班', phone: '13900139001', email: 'xiaoming@example.com', enrollmentDate: '2024-09-01', status: 1, createTime: '2024-01-01 10:00:00' },
  { userId: 102, username: 'student2', realName: '小红', gender: '女', studentNo: 'S2024002', className: '计算机一班', phone: '13900139002', email: 'xiaohong@example.com', enrollmentDate: '2024-09-01', status: 1, createTime: '2024-01-02 10:00:00' },
  { userId: 103, username: 'student3', realName: '小刚', gender: '男', studentNo: 'S2024003', className: '计算机二班', phone: '13900139003', email: 'xiaogang@example.com', enrollmentDate: '2024-09-01', status: 1, createTime: '2024-01-03 10:00:00' },
  { userId: 104, username: 'student4', realName: '小丽', gender: '女', studentNo: 'S2024004', className: '数学一班', phone: '13900139004', email: 'xiaoli@example.com', enrollmentDate: '2024-09-01', status: 0, createTime: '2024-01-04 10:00:00' },
  { userId: 105, username: 'student5', realName: '小强', gender: '男', studentNo: 'S2024005', className: '数学一班', phone: '13900139005', email: 'xiaoqiang@example.com', enrollmentDate: '2024-09-01', status: 1, createTime: '2024-01-05 10:00:00' }
])

const searchQuery = ref('')
const classFilter = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(studentsData.value.length)

const handleAdd = () => {
  router.push('/admin/student/add')
}

const handleEdit = (row: any) => {
  // 编辑功能，实际项目中可以传递参数到编辑页面
  ElMessage.info(`编辑学生：${row.realName}`)
}

const handleDelete = (userId: number) => {
  // 删除功能
  ElMessageBox.confirm('确定要删除该学生吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    // 实际项目中调用API删除
    studentsData.value = studentsData.value.filter(item => item.userId !== userId)
    total.value = studentsData.value.length
    ElMessage.success('删除成功')
  }).catch(() => {
    // 取消删除
  })
}

const handleSearch = () => {
  // 搜索功能
  ElMessage.info(`搜索：${searchQuery.value}，班级：${classFilter.value}`)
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