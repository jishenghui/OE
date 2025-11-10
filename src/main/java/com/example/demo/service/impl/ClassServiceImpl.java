package com.example.demo.service.impl;

import com.example.demo.entity.Class;
import com.example.demo.mapper.ClassMapper;
import com.example.demo.service.IClassService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 班级表 服务实现类
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@Service
public class ClassServiceImpl extends ServiceImpl<ClassMapper, Class> implements IClassService {

}
