package com.example.demo.controller;


import com.example.demo.entity.CourseAllocation;
import com.example.demo.service.ICourseAllocationService;
import com.example.demo.utils.AjaxJson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 课程分配表 前端控制器
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/course-allocation")
public class CourseAllocationController {
    
    @Autowired
    private ICourseAllocationService courseAllocationService;
    
    @RequestMapping("/add")
    public AjaxJson add(@RequestBody CourseAllocation courseAllocation) {
        return courseAllocationService.save(courseAllocation) ? AjaxJson.getSuccess("添加成功") : AjaxJson.getError("添加失败");
    }
    
    @RequestMapping("/delete")
    public AjaxJson delete(@RequestParam Integer id) {
        return courseAllocationService.removeById(id) ? AjaxJson.getSuccess("删除成功") : AjaxJson.getError("删除失败");
    }
    
    @RequestMapping("/update")
    public AjaxJson update(@RequestBody CourseAllocation courseAllocation) {
        return courseAllocationService.updateById(courseAllocation) ? AjaxJson.getSuccess("修改成功") : AjaxJson.getError("修改失败");
    }
    
    @RequestMapping("/query")
    public AjaxJson query() {
        return AjaxJson.getPageData(courseAllocationService.count(), courseAllocationService.list());
    }
    
    @RequestMapping("/query/id")
    public AjaxJson query(@RequestParam Integer id) {
        return AjaxJson.getSuccessData(courseAllocationService.getById(id));
    }
}