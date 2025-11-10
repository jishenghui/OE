<template>
  <div class="fullscreen-container">
    <div class="content-wrapper">
      <el-card class="add-question-card">
      <template #header>
        <div class="card-header">
          <span>添加题目</span>
        </div>
      </template>
      <el-form :model="questionForm" :rules="rules" ref="questionFormRef" label-width="120px">
        <el-form-item label="所属课程" prop="courseId">
          <el-select v-model="questionForm.courseId" placeholder="请选择课程">
            <el-option label="高等数学" value="1"></el-option>
            <el-option label="线性代数" value="2"></el-option>
            <el-option label="概率论" value="3"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="题目类型" prop="questionType">
          <el-select v-model="questionForm.questionType" placeholder="请选择题型">
            <el-option label="单选题" value="1"></el-option>
            <el-option label="多选题" value="2"></el-option>
            <el-option label="判断题" value="3"></el-option>
            <el-option label="简答题" value="4"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="题目内容" prop="questionContent">
          <el-input v-model="questionForm.questionContent" type="textarea" :rows="4" placeholder="请输入题目内容" />
        </el-form-item>
        <el-form-item v-if="questionForm.questionType !== '4'" label="选项A" prop="optionA">
          <el-input v-model="questionForm.optionA" placeholder="请输入选项A" />
        </el-form-item>
        <el-form-item v-if="questionForm.questionType !== '4'" label="选项B" prop="optionB">
          <el-input v-model="questionForm.optionB" placeholder="请输入选项B" />
        </el-form-item>
        <el-form-item v-if="questionForm.questionType === '1' || questionForm.questionType === '2'" label="选项C"
          prop="optionC">
          <el-input v-model="questionForm.optionC" placeholder="请输入选项C" />
        </el-form-item>
        <el-form-item v-if="questionForm.questionType === '1' || questionForm.questionType === '2'" label="选项D"
          prop="optionD">
          <el-input v-model="questionForm.optionD" placeholder="请输入选项D" />
        </el-form-item>
        <el-form-item v-if="questionForm.questionType === '3'" label="正确答案" prop="answer">
          <el-radio-group v-model="questionForm.answer">
            <el-radio label="对">对</el-radio>
            <el-radio label="错">错</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item v-else-if="questionForm.questionType === '1'" label="正确答案" prop="answer">
          <el-select v-model="questionForm.answer" placeholder="请选择正确答案">
            <el-option label="A" value="A"></el-option>
            <el-option label="B" value="B"></el-option>
            <el-option label="C" value="C"></el-option>
            <el-option label="D" value="D"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item v-else-if="questionForm.questionType === '2'" label="正确答案" prop="answer">
          <el-select v-model="questionForm.answer" multiple placeholder="请选择正确答案">
            <el-option label="A" value="A"></el-option>
            <el-option label="B" value="B"></el-option>
            <el-option label="C" value="C"></el-option>
            <el-option label="D" value="D"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item v-if="questionForm.questionType === '4'" label="参考答案" prop="referenceAnswer">
          <el-input v-model="questionForm.referenceAnswer" type="textarea" :rows="6" placeholder="请输入参考答案" />
        </el-form-item>
        <el-form-item label="分值" prop="score">
          <el-input-number v-model="questionForm.score" :min="1" :max="100" style="width: 100%" />
        </el-form-item>
        <el-form-item label="难度" prop="difficulty">
          <el-rate v-model="questionForm.difficulty" :texts="['简单', '中等', '困难']" />
        </el-form-item>
        <el-form-item label="解析" prop="analysis">
          <el-input v-model="questionForm.analysis" type="textarea" :rows="4" placeholder="请输入解析" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit">提交</el-button>
          <el-button @click="handleCancel">取消</el-button>
        </el-form-item>
      </el-form>
      </el-card>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, reactive, computed } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'

const router = useRouter()
const questionFormRef = ref()

const questionForm = reactive({
  courseId: '',
  questionType: '',
  questionContent: '',
  optionA: '',
  optionB: '',
  optionC: '',
  optionD: '',
  answer: '',
  referenceAnswer: '',
  score: 5,
  difficulty: 2, // 1-简单, 2-中等, 3-困难
  analysis: ''
})

// 定义规则类型
interface FormRules {
  [key: string]: Array<{
    required: boolean;
    message: string;
    trigger: string;
  }>;
}

// 根据题型动态生成验证规则
const rules = computed(() => {
  const baseRules: FormRules = {
    courseId: [
      { required: true, message: '请选择所属课程', trigger: 'change' }
    ],
    questionType: [
      { required: true, message: '请选择题型', trigger: 'change' }
    ],
    questionContent: [
      { required: true, message: '请输入题目内容', trigger: 'blur' }
    ],
    score: [
      { required: true, message: '请输入分值', trigger: 'blur' }
    ],
    difficulty: [
      { required: true, message: '请选择难度', trigger: 'change' }
    ]
  };

  // 根据不同题型添加不同的验证规则
  if (questionForm.questionType !== '4') {
    baseRules.optionA = [{ required: true, message: '请输入选项A', trigger: 'blur' }];
    baseRules.optionB = [{ required: true, message: '请输入选项B', trigger: 'blur' }];
    if (questionForm.questionType === '1' || questionForm.questionType === '2') {
      baseRules.optionC = [{ required: true, message: '请输入选项C', trigger: 'blur' }];
      baseRules.optionD = [{ required: true, message: '请输入选项D', trigger: 'blur' }];
    }
    baseRules.answer = [{ required: true, message: '请选择正确答案', trigger: 'change' }];
  } else {
    baseRules.referenceAnswer = [{ required: true, message: '请输入参考答案', trigger: 'blur' }];
  }

  return baseRules
})

const handleSubmit = async () => {
  try {
    // 表单验证
    await questionFormRef.value.validate()

    // 模拟添加题目请求（实际项目中应调用API）
    ElMessage.success('题目添加成功')
    // 跳转回题目列表页面
    router.push('/teacher/question/list')
  } catch (error) {
    console.error('表单验证失败:', error)
  }
}

const handleCancel = () => {
  router.back()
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

.add-question-card {
  width: 100%;
  max-width: 800px;
  margin: 0 auto;
  flex: 1;
  display: flex;
  flex-direction: column;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .fullscreen-container {
    padding: 10px;
  }
  
  .add-question-card {
    max-width: 100%;
  }
}

.card-header {
  font-size: 18px;
  font-weight: bold;
}
</style>