package com.example.demo.service;

import com.example.demo.entity.QuestionBank;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.utils.AjaxJson;
import com.example.demo.vo.QuestionBankVo;

import java.util.List;

/**
 * <p>
 * 题库表 服务类
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
public interface IQuestionBankService extends IService<QuestionBank> {

    AjaxJson updataTeacherId(QuestionBank questionBank, Integer userId);

    List<QuestionBankVo> find();

    AjaxJson add(QuestionBankVo questionBank);
}
