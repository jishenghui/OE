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
 * 学生考试记录表
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("student_exam")
public class StudentExam implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 记录ID
     */
    @TableId(value = "se_id", type = IdType.AUTO)
    private Integer seId;

    /**
     * 学生ID（关联student表）
     */
    private Integer studentId;

    /**
     * 考试ID（关联exam表）
     */
    private Integer examId;

    /**
     * 开始答题时间
     */
    private LocalDateTime startTime;

    /**
     * 提交时间（NULL表示未提交）
     */
    private LocalDateTime submitTime;

    /**
     * 总分
     */
    private BigDecimal totalScore;

    /**
     * 状态：0-进行中，1-已提交，2-超时未提交
     */
    private Integer status;


}
