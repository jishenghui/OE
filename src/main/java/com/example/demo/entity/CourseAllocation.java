package com.example.demo.entity;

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
 * 课程分配表
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("course_allocation")
public class CourseAllocation implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 分配ID
     */
    @TableId(value = "allocation_id", type = IdType.AUTO)
    private Integer allocationId;

    /**
     * 教师ID（关联teacher表）
     */
    private Integer teacherId;

    /**
     * 课程ID（关联course表）
     */
    private Integer courseId;

    /**
     * 班级ID（关联class表）
     */
    private Integer classId;

    /**
     * 学期（如：2023-2024学年第1学期）
     */
    private String semester;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;


}
