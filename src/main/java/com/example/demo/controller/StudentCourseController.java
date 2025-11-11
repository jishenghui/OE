package com.example.demo.controller;


import com.example.demo.entity.StudentCourse;
import com.example.demo.service.IStudentCourseService;
import com.example.demo.utils.AjaxJson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 学生选课表 前端控制器
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/student-course")
public class StudentCourseController {
    
    @Autowired
    private IStudentCourseService studentCourseService;
    
    @RequestMapping("/add")
    public AjaxJson add(@RequestBody StudentCourse studentCourse) {
        return studentCourseService.save(studentCourse) ? AjaxJson.getSuccess("添加成功") : AjaxJson.getError("添加失败");
    }
    
    @RequestMapping("/delete")
    public AjaxJson delete(@RequestParam Integer id) {
        return studentCourseService.removeById(id) ? AjaxJson.getSuccess("删除成功") : AjaxJson.getError("删除失败");
    }
    
    @RequestMapping("/update")
    public AjaxJson update(@RequestBody StudentCourse studentCourse) {
        return studentCourseService.updateById(studentCourse) ? AjaxJson.getSuccess("修改成功") : AjaxJson.getError("修改失败");
    }
    
    @RequestMapping("/query")
    public AjaxJson query() {
        return AjaxJson.getPageData(studentCourseService.count(), studentCourseService.list());
    }
    
    @RequestMapping("/query/id")
    public AjaxJson query(@RequestParam Integer id) {
        return AjaxJson.getSuccessData(studentCourseService.getById(id));
    }
}