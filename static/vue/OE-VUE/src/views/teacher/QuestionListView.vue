<template>
  <div class="fullscreen-container">
    <div class="content-wrapper">
      <el-card>
      <template #header>
        <div class="card-header">
          <span>题库管理</span>
          <el-button type="primary" @click="handleAdd">添加题目</el-button>
        </div>
      </template>
      <div class="search-bar">
        <el-input v-model="searchQuery" placeholder="请输入题目内容" prefix-icon="Search" style="width: 400px;" />
        <el-select v-model="courseFilter" placeholder="选择课程" style="width: 200px; margin-left: 10px;">
          <el-option label="全部课程" value=""></el-option>
          <el-option label="高等数学" value="1"></el-option>
          <el-option label="线性代数" value="2"></el-option>
          <el-option label="概率论" value="3"></el-option>
        </el-select>
        <el-select v-model="typeFilter" placeholder="选择题型" style="width: 200px; margin-left: 10px;">
          <el-option label="全部题型" value=""></el-option>
          <el-option label="单选题" value="1"></el-option>
          <el-option label="多选题" value="2"></el-option>
          <el-option label="判断题" value="3"></el-option>
          <el-option label="简答题" value="4"></el-option>
        </el-select>
        <el-button type="primary" @click="handleSearch">搜索</el-button>
      </div>
      <el-table :data="questionsData" style="width: 100%">
        <el-table-column prop="questionId" label="题目ID" width="80"></el-table-column>
        <el-table-column prop="courseName" label="所属课程" width="120"></el-table-column>
        <el-table-column prop="typeName" label="题型" width="100"></el-table-column>
        <el-table-column prop="questionContent" label="题目内容">
          <template #default="{ row }">
            <div class="question-content">{{ row.questionContent }}</div>
          </template>
        </el-table-column>
        <el-table-column prop="score" label="分值" width="80"></el-table-column>
        <el-table-column prop="difficulty" label="难度" width="80">
          <template #default="{ row }">
            <el-tag v-if="row.difficulty === '简单'" type="success">简单</el-tag>
            <el-tag v-else-if="row.difficulty === '中等'" type="warning">中等</el-tag>
            <el-tag v-else type="danger">困难</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
        <el-table-column label="操作" width="150">
          <template #default="{ row }">
            <el-button type="primary" size="small" @click="handleEdit(row)"><Edit />编辑</el-button>
            <el-button type="danger" size="small" @click="handleDelete(row.questionId)"><Delete />删除</el-button>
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

// 模拟题目数据
const questionsData = ref([
  { questionId: 1, courseName: '高等数学', typeName: '单选题', questionContent: '1+1等于多少？', score: 5, difficulty: '简单', createTime: '2024-01-01 10:00:00' },
  { questionId: 2, courseName: '线性代数', typeName: '多选题', questionContent: '以下哪些是矩阵的基本运算？', score: 10, difficulty: '中等', createTime: '2024-01-02 10:00:00' },
  { questionId: 3, courseName: '概率论', typeName: '判断题', questionContent: '概率的取值范围是0到1。', score: 2, difficulty: '简单', createTime: '2024-01-03 10:00:00' },
  { questionId: 4, courseName: '高等数学', typeName: '简答题', questionContent: '简述微积分的基本定理。', score: 15, difficulty: '困难', createTime: '2024-01-04 10:00:00' },
  { questionId: 5, courseName: '线性代数', typeName: '单选题', questionContent: '行列式的性质有哪些？', score: 5, difficulty: '中等', createTime: '2024-01-05 10:00:00' }
])

const searchQuery = ref('')
const courseFilter = ref('')
const typeFilter = ref('')
const currentPage = ref(1)
const pageSize = ref(10)
const total = ref(questionsData.value.length)

const handleAdd = () => {
  router.push('/teacher/question/add')
}

const handleEdit = (row: any) => {
  // 编辑功能
  ElMessage.info(`编辑题目：${row.questionContent}`)
}

const handleDelete = (questionId: number) => {
  // 删除功能
  ElMessageBox.confirm('确定要删除该题目吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    questionsData.value = questionsData.value.filter(item => item.questionId !== questionId)
    total.value = questionsData.value.length
    ElMessage.success('删除成功')
  }).catch(() => {
    // 取消删除
  })
}

const handleSearch = () => {
  // 搜索功能
  ElMessage.info(`搜索：${searchQuery.value}，课程：${courseFilter.value}，题型：${typeFilter.value}`)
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
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background-color: #f5f5f5;
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
  overflow: auto;
}

.content-wrapper {
  width: 100%;
  max-width: 1200px;
  height: 100%;
  display: flex;
  flex-direction: column;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .fullscreen-container {
    padding: 10px;
  }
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

.question-content {
  max-width: 400px;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>