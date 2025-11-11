package com.example.demo.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @Title: exanAddVo
 * @Author 纪圣辉
 * @Package com.example.demo.vo
 * @Date 2025/11/11 16:27
 * @description:
 */
@Data
public class examAddVo {
    /**
     * 创建教师ID（关联teacher表）
     */
    private Integer teacherId;

    /**
     * 所属课程ID（关联course表）
     */
    private Integer courseId;

    /**
     * 考试ID
     */
    private Integer examId;

    /**
     * 考试名称
     */
    private String examName;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 总分
     */
    private BigDecimal totalScore;

    /**
     * 考试时长（分钟，可为空表示不限制）
     */
    private Integer examDuration;

    /**
     * 考试说明
     */
    private String description;
    /**
     * 题目列表
     */
    private List<questionVo> questionList;

    @Data
    public static class questionVo {

        /**
         * 该题目在本次考试中的分值
         */
        private BigDecimal score;

        /**
         * 题目ID（关联question_bank表）
         */
        private Integer questionId;

        /**
         * 题型ID（关联question_type表）
         */
        private Integer typeId;

    }
}
