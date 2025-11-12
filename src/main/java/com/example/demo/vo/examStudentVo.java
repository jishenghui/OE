package com.example.demo.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * @Title: examStudentVo
 * @Author 纪圣辉
 * @Package com.example.demo.vo
 * @Date 2025/11/12 11:23
 * @description:
 */
@Data
public class examStudentVo {

    /**
     * 考试ID
     */
    @TableId(value = "exam_id", type = IdType.AUTO)
    private Integer examId;

    /**
     * 所属课程
     */
    private String courseName;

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
     * 状态：0-未开始，1-进行中，2-已结束,3-已提交,4-已超时未提交
     * TODO 需要做定时任务修改状态，但毕竟只是一个一天速成，不做！
     */
    private Integer status;
}
