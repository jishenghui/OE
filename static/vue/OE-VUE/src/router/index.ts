import { createRouter, createWebHistory } from 'vue-router'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      redirect: '/login'
    },
    // 基础路由
    {
      path: '/test',
      name: 'test',
      component: () => import('../views/TestPage.vue')
    },
    {
      path: '/login',
      name: 'login',
      component: () => import('../views/LoginView.vue')
    },
    {
      path: '/register',
      name: 'register',
      component: () => import('../views/RegisterView.vue')
    },
    {
      path: '/about',
      name: 'about',
      component: () => import('../views/AboutView.vue')
    },
    {
      path: '/home',
      name: 'home',
      component: () => import('../views/HomeView.vue')
    },
    // 管理员路由
    {
      path: '/admin',
      redirect: '/admin/dashboard',
      children: [
        {
          path: 'dashboard',
          name: 'adminDashboard',
          component: () => import('../views/admin/DashboardView.vue')
        },
        {
          path: 'teacher/list',
          name: 'teacherList',
          component: () => import('../views/admin/TeacherListView.vue')
        },
        {
          path: 'teacher/add',
          name: 'addTeacher',
          component: () => import('../views/admin/AddTeacherView.vue')
        },
        {
          path: 'student/list',
          name: 'studentList',
          component: () => import('../views/admin/StudentListView.vue')
        },
        {
          path: 'student/add',
          name: 'addStudent',
          component: () => import('../views/admin/AddStudentView.vue')
        },
        {
          path: 'change-password',
          name: 'adminChangePassword',
          component: () => import('../views/admin/ChangePasswordView.vue')
        }
      ]
    },
    // 教师路由
    {
      path: '/teacher',
      redirect: '/teacher/dashboard',
      children: [
        {
          path: 'dashboard',
          name: 'teacherDashboard',
          component: () => import('../views/teacher/DashboardView.vue')
        },
        {
          path: 'question/list',
          name: 'questionList',
          component: () => import('../views/teacher/QuestionListView.vue')
        },
        {
          path: 'question/add',
          name: 'addQuestion',
          component: () => import('../views/teacher/AddQuestionView.vue')
        },
        {
          path: 'exam/list',
          name: 'examList',
          component: () => import('../views/teacher/ExamListView.vue')
        },
        {
          path: 'exam/create',
          name: 'createExam',
          component: () => import('../views/teacher/CreateExamView.vue')
        }
      ]
    },
    // 学生路由
    {
      path: '/student',
      redirect: '/student/dashboard',
      children: [
        {
          path: 'dashboard',
          name: 'studentDashboard',
          component: () => import('../views/student/DashboardView.vue')
        },
        {
          path: 'exam/current',
          name: 'currentExam',
          component: () => import('../views/student/CurrentExamView.vue')
        },
        {
          path: 'score/list',
          name: 'studentScoreList',
          component: () => import('../views/student/ScoreListView.vue')
        },
        {
          path: 'course/selection',
          name: 'courseSelect',
          component: () => import('../views/student/CourseSelectView.vue')
        }
      ]
    }
  ]
})

// 全局路由守卫
router.beforeEach((to, from, next) => {
  // 允许访问测试页面
  if (to.path === '/test') {
    next()
    return
  }
  
  const userInfo = localStorage.getItem('userInfo')
  
  // 如果访问登录页或注册页，直接放行
  if (to.path === '/login' || to.path === '/register') {
    next()
    return
  }
  
  // 如果没有用户信息，重定向到登录页
  if (!userInfo) {
    next('/login')
    return
  }
  
  // 检查用户角色是否有权限访问当前路由
  const { roleId } = JSON.parse(userInfo)
  if (to.path.includes('/admin') && roleId !== '1') {
    next('/login')
  } else if (to.path.includes('/teacher') && roleId !== '2') {
    next('/login')
  } else if (to.path.includes('/student') && roleId !== '3') {
    next('/login')
  } else {
    next()
  }
})

export default router
