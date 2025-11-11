package com.example.demo.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Title: QuestionBankVo
 * @Author 纪圣辉
 * @Package com.example.demo.vo
 * @Date 2025/11/11 10:53
 * @description:
 */
@Data
public class QuestionBankVo {


    /**
     * 题目ID
     */
    @TableId(value = "question_id", type = IdType.AUTO)
    private Integer questionId;

    /**
     * 所属课程ID（关联course表）
     */
    private Integer courseId;

    /**
     * 题型ID（关联question_type表）
     */
    private Integer typeId;

    /**
     * 所属课程（关联course表）
     */
    private String course;

    /**
     * 题型ID（关联question_type表）
     */
    private String type;

    /**
     * 题目内容
     */
    private String questionContent;

    /**
     * 选项A（适用于选择题）
     */
    private String optionA;

    /**
     * 选项B（适用于选择题）
     */
    private String optionB;

    /**
     * 选项C（适用于选择题）
     */
    private String optionC;

    /**
     * 选项D（适用于选择题）
     */
    private String optionD;

    /**
     * 正确答案
     */
    private String correctAnswer;

    /**
     * 题目分值
     */
    private BigDecimal score;

    /**
     * 难度等级
     */
    private String difficulty;

}
