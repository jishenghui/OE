-- 创建数据库
CREATE DATABASE IF NOT EXISTS online_exam_system CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE online_exam_system;

-- 创建角色表（存储用户角色：管理员、教师、考生）
CREATE TABLE IF NOT EXISTS role
(
    role_id     INT PRIMARY KEY AUTO_INCREMENT COMMENT '角色ID',
    role_name   VARCHAR(20) NOT NULL UNIQUE COMMENT '角色名称：管理员/教师/考生',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE = InnoDB COMMENT '角色表';

-- 创建用户表（存储所有用户的通用信息）
CREATE TABLE IF NOT EXISTS user
(
    user_id     INT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
    username    VARCHAR(50)  NOT NULL UNIQUE COMMENT '用户名（登录账号）',
    password    VARCHAR(100) NOT NULL COMMENT '密码（加密存储）',
    role_id     INT          NOT NULL COMMENT '角色ID（关联role表）',
    real_name   VARCHAR(50)  NOT NULL COMMENT '真实姓名',
    gender      ENUM ('男', '女', '未知') DEFAULT '未知' COMMENT '性别',
    phone       VARCHAR(20) UNIQUE COMMENT '手机号',
    email       VARCHAR(100) UNIQUE COMMENT '邮箱',
    status      TINYINT                   DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
    create_time TIMESTAMP                 DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP                 DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (role_id) REFERENCES role (role_id) ON DELETE RESTRICT
) ENGINE = InnoDB COMMENT '用户表';

-- 创建班级表
CREATE TABLE IF NOT EXISTS class
(
    class_id    INT PRIMARY KEY AUTO_INCREMENT COMMENT '班级ID',
    class_name  VARCHAR(50) NOT NULL UNIQUE COMMENT '班级名称',
    grade       VARCHAR(20) COMMENT '年级（如：2023级）',
    major       VARCHAR(50) COMMENT '专业',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE = InnoDB COMMENT '班级表';

-- 创建学生信息表（关联用户表和班级表）
CREATE TABLE IF NOT EXISTS student
(
    student_id      INT PRIMARY KEY AUTO_INCREMENT COMMENT '学生ID',
    user_id         INT         NOT NULL UNIQUE COMMENT '关联用户表的用户ID',
    class_id        INT COMMENT '班级ID（关联class表）',
    student_no      VARCHAR(20) NOT NULL UNIQUE COMMENT '学号',
    enrollment_date DATE COMMENT '入学日期',
    create_time     TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time     TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (user_id) REFERENCES user (user_id) ON DELETE CASCADE,
    FOREIGN KEY (class_id) REFERENCES class (class_id) ON DELETE SET NULL
) ENGINE = InnoDB COMMENT '学生信息表';

-- 创建教师信息表（关联用户表）
CREATE TABLE IF NOT EXISTS teacher
(
    teacher_id  INT PRIMARY KEY AUTO_INCREMENT COMMENT '教师ID',
    user_id     INT         NOT NULL UNIQUE COMMENT '关联用户表的用户ID',
    teacher_no  VARCHAR(20) NOT NULL UNIQUE COMMENT '教师编号',
    title       VARCHAR(50) COMMENT '职称（如：讲师、教授）',
    department  VARCHAR(50) COMMENT '所属部门',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (user_id) REFERENCES user (user_id) ON DELETE CASCADE
) ENGINE = InnoDB COMMENT '教师信息表';

-- 创建课程表
CREATE TABLE IF NOT EXISTS course
(
    course_id   INT PRIMARY KEY AUTO_INCREMENT COMMENT '课程ID',
    course_name VARCHAR(100) NOT NULL COMMENT '课程名称',
    course_code VARCHAR(50)  NOT NULL UNIQUE COMMENT '课程编码',
    credit      DECIMAL(3, 1) COMMENT '学分',
    description TEXT COMMENT '课程描述',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) ENGINE = InnoDB COMMENT '课程表';

-- 创建课程分配表（教师-课程-班级关联）
CREATE TABLE IF NOT EXISTS course_allocation
(
    allocation_id INT PRIMARY KEY AUTO_INCREMENT COMMENT '分配ID',
    teacher_id    INT         NOT NULL COMMENT '教师ID（关联teacher表）',
    course_id     INT         NOT NULL COMMENT '课程ID（关联course表）',
    class_id      INT         NOT NULL COMMENT '班级ID（关联class表）',
    semester      VARCHAR(20) NOT NULL COMMENT '学期（如：2023-2024学年第1学期）',
    create_time   TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time   TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    UNIQUE KEY uk_teacher_course_class_semester (teacher_id, course_id, class_id, semester),
    FOREIGN KEY (teacher_id) REFERENCES teacher (teacher_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES course (course_id) ON DELETE CASCADE,
    FOREIGN KEY (class_id) REFERENCES class (class_id) ON DELETE CASCADE
) ENGINE = InnoDB COMMENT '课程分配表';

-- 创建学生选课表
CREATE TABLE IF NOT EXISTS student_course
(
    sc_id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '选课ID',
    student_id     INT NOT NULL COMMENT '学生ID（关联student表）',
    course_id      INT NOT NULL COMMENT '课程ID（关联course表）',
    selection_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '选课时间',
    UNIQUE KEY uk_student_course (student_id, course_id),
    FOREIGN KEY (student_id) REFERENCES student (student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES course (course_id) ON DELETE CASCADE
) ENGINE = InnoDB COMMENT '学生选课表';

-- 创建题目类型表
CREATE TABLE IF NOT EXISTS question_type
(
    type_id     INT PRIMARY KEY AUTO_INCREMENT COMMENT '题型ID',
    type_name   VARCHAR(20) NOT NULL UNIQUE COMMENT '题型名称（如：单选题、多选题、判断题、简答题）',
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) ENGINE = InnoDB COMMENT '题目类型表';

-- 创建题库表
CREATE TABLE IF NOT EXISTS question_bank
(
    question_id      INT PRIMARY KEY AUTO_INCREMENT COMMENT '题目ID',
    teacher_id       INT           NOT NULL COMMENT '创建教师ID（关联teacher表）',
    course_id        INT           NOT NULL COMMENT '所属课程ID（关联course表）',
    type_id          INT           NOT NULL COMMENT '题型ID（关联question_type表）',
    question_content TEXT          NOT NULL COMMENT '题目内容',
    option_a         VARCHAR(255) COMMENT '选项A（适用于选择题）',
    option_b         VARCHAR(255) COMMENT '选项B（适用于选择题）',
    option_c         VARCHAR(255) COMMENT '选项C（适用于选择题）',
    option_d         VARCHAR(255) COMMENT '选项D（适用于选择题）',
    correct_answer   TEXT          NOT NULL COMMENT '正确答案',
    score            DECIMAL(5, 2) NOT NULL        DEFAULT 0 COMMENT '题目分值',
    difficulty       ENUM ('简单', '中等', '困难') DEFAULT '中等' COMMENT '难度等级',
    create_time      TIMESTAMP                     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time      TIMESTAMP                     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (teacher_id) REFERENCES teacher (teacher_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES course (course_id) ON DELETE CASCADE,
    FOREIGN KEY (type_id) REFERENCES question_type (type_id) ON DELETE RESTRICT
) ENGINE = InnoDB COMMENT '题库表';

-- 创建考试表
CREATE TABLE IF NOT EXISTS exam
(
    exam_id       INT PRIMARY KEY AUTO_INCREMENT COMMENT '考试ID',
    teacher_id    INT           NOT NULL COMMENT '创建教师ID（关联teacher表）',
    course_id     INT           NOT NULL COMMENT '所属课程ID（关联course表）',
    exam_name     VARCHAR(100)  NOT NULL COMMENT '考试名称',
    start_time    DATETIME      NOT NULL COMMENT '开始时间',
    end_time      DATETIME      NOT NULL COMMENT '结束时间',
    total_score   DECIMAL(6, 2) NOT NULL COMMENT '总分',
    exam_duration INT COMMENT '考试时长（分钟，可为空表示不限制）',
    description   TEXT COMMENT '考试说明',
    status        TINYINT   DEFAULT 0 COMMENT '状态：0-未开始，1-进行中，2-已结束',
    create_time   TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time   TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    FOREIGN KEY (teacher_id) REFERENCES teacher (teacher_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES course (course_id) ON DELETE CASCADE
) ENGINE = InnoDB COMMENT '考试表';

-- 创建考试题目关联表（考试包含的题目）
CREATE TABLE IF NOT EXISTS exam_question
(
    eq_id       INT PRIMARY KEY AUTO_INCREMENT COMMENT '关联ID',
    exam_id     INT           NOT NULL COMMENT '考试ID（关联exam表）',
    question_id INT           NOT NULL COMMENT '题目ID（关联question_bank表）',
    score       DECIMAL(5, 2) NOT NULL COMMENT '该题目在本次考试中的分值',
    UNIQUE KEY uk_exam_question (exam_id, question_id),
    FOREIGN KEY (exam_id) REFERENCES exam (exam_id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES question_bank (question_id) ON DELETE CASCADE
) ENGINE = InnoDB COMMENT '考试题目关联表';

-- 创建学生考试记录表
CREATE TABLE IF NOT EXISTS student_exam
(
    se_id       INT PRIMARY KEY AUTO_INCREMENT COMMENT '记录ID',
    student_id  INT      NOT NULL COMMENT '学生ID（关联student表）',
    exam_id     INT      NOT NULL COMMENT '考试ID（关联exam表）',
    start_time  DATETIME NOT NULL COMMENT '开始答题时间',
    submit_time DATETIME COMMENT '提交时间（NULL表示未提交）',
    total_score DECIMAL(6, 2) DEFAULT 0 COMMENT '总分',
    status      TINYINT       DEFAULT 0 COMMENT '状态：0-进行中，1-已提交，2-超时未提交',
    UNIQUE KEY uk_student_exam (student_id, exam_id),
    FOREIGN KEY (student_id) REFERENCES student (student_id) ON DELETE CASCADE,
    FOREIGN KEY (exam_id) REFERENCES exam (exam_id) ON DELETE CASCADE
) ENGINE = InnoDB COMMENT '学生考试记录表';

-- 创建学生答题表
CREATE TABLE IF NOT EXISTS student_answer
(
    sa_id          INT PRIMARY KEY AUTO_INCREMENT COMMENT '答题ID',
    se_id          INT NOT NULL COMMENT '学生考试记录ID（关联student_exam表）',
    question_id    INT NOT NULL COMMENT '题目ID（关联question_bank表）',
    student_answer TEXT COMMENT '学生答案',
    obtained_score DECIMAL(5, 2) DEFAULT 0 COMMENT '获得分数',
    UNIQUE KEY uk_se_question (se_id, question_id),
    FOREIGN KEY (se_id) REFERENCES student_exam (se_id) ON DELETE CASCADE,
    FOREIGN KEY (question_id) REFERENCES question_bank (question_id) ON DELETE CASCADE
) ENGINE = InnoDB COMMENT '学生答题表';

-- 初始化角色数据
INSERT INTO role (role_name)
VALUES ('管理员'),
       ('教师'),
       ('考生');
-- 初始化用户数据
INSERT INTO user (username, password, role_id, real_name)
VALUES ('admin', '$2a$10$62fSJ4Vv.3K9sXJXQCM8EuIk2QnW5fAzKyRmO.JjgZ9A3kJQHLBNe', 1, '管理员'),
       ('teacher', '$2a$10$.FHz5Hmuli3xDE6OIJFEweox3glK7r.cLeM1lHvDY8wz6m2vDfVJq', 2, '教师'),
       ('student', '$2a$10$FqXkHkSdJO2PPeYS/iJxZ.HkC6NYI8jp0dZcHuxWh4OJQIN3uL0/S', 3, '学生');