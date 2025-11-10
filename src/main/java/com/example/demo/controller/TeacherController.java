package com.example.demo.controller;


import com.example.demo.entity.Teacher;
import com.example.demo.service.ITeacherService;
import com.example.demo.utils.AjaxJson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 教师信息表 前端控制器
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    ITeacherService teacherService;

    /**
     * 管理员对所有教师的增删改查
     */
    @RequestMapping("/add")
    public AjaxJson add(Teacher teacher) {
        return teacherService.save(teacher) ? AjaxJson.getSuccess("添加成功") : AjaxJson.getError("添加失败");
    }
    @RequestMapping("/delete")
    public AjaxJson delete(@RequestParam Integer id) {
        return teacherService.removeById(id) ? AjaxJson.getSuccess("删除成功") : AjaxJson.getError("删除失败");
    }
    @RequestMapping("/update")
    public AjaxJson update(Teacher teacher) {
        return teacherService.updateById(teacher) ? AjaxJson.getSuccess("修改成功") : AjaxJson.getError("修改失败");
    }
    @RequestMapping("/query")
    public AjaxJson query() {
        return AjaxJson.getPageData(teacherService.count(), teacherService.list());
    }
    @RequestMapping("/query/id")
    public AjaxJson query(@RequestParam Integer id) {
        return AjaxJson.getSuccessData(teacherService.getById(id));
    }



    @RequestMapping("/delete/teacherNo")
    public AjaxJson deleteByTeacherNo(@RequestParam String teacherNo) {
        return teacherService.deleteByTeacherNo(teacherNo);
    }

    @RequestMapping("/query/TeacherNo")
    public AjaxJson queryByTeacherNo(@RequestParam String teacherNo) {
        return AjaxJson.getSuccessData(teacherService.listByTeacherNo(teacherNo));
    }
}
