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
 * 考试表
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("exam")
public class Exam implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 考试ID
     */
    @TableId(value = "exam_id", type = IdType.AUTO)
    private Integer examId;

    /**
     * 创建教师ID（关联teacher表）
     */
    private Integer teacherId;

    /**
     * 所属课程ID（关联course表）
     */
    private Integer courseId;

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
     * 状态：0-未开始，1-进行中，2-已结束
     * TODO 需要做定时任务修改状态，但毕竟只是一个一天速成，不做！
     */
    private Integer status;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;


}
