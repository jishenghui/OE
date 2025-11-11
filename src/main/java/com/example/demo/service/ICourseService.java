package com.example.demo.service;

import com.example.demo.entity.Course;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.demo.vo.courseSelectVo;

import java.util.List;

/**
 * <p>
 * 课程表 服务类
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
public interface ICourseService extends IService<Course> {

    List<courseSelectVo> queryE();
}
