package com.example.demo.entity;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 题库表
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("question_bank")
public class QuestionBank implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 题目ID
     */
    @TableId(value = "question_id", type = IdType.AUTO)
    private Integer questionId;

    /**
     * 创建教师ID（关联teacher表）
     */
    private Integer teacherId;

    /**
     * 所属课程ID（关联course表）
     */
    private Integer courseId;

    /**
     * 题型ID（关联question_type表）
     */
    private Integer typeId;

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

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;


}
