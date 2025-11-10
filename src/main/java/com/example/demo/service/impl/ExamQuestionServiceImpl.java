package com.example.demo.service.impl;

import com.example.demo.entity.ExamQuestion;
import com.example.demo.mapper.ExamQuestionMapper;
import com.example.demo.service.IExamQuestionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 考试题目关联表 服务实现类
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@Service
public class ExamQuestionServiceImpl extends ServiceImpl<ExamQuestionMapper, ExamQuestion> implements IExamQuestionService {

}
