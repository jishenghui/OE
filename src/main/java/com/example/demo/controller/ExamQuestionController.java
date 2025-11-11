package com.example.demo.controller;


import com.example.demo.entity.ExamQuestion;
import com.example.demo.service.IExamQuestionService;
import com.example.demo.utils.AjaxJson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 考试题目关联表 前端控制器
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/exam-question")
public class ExamQuestionController {
    
    @Autowired
    private IExamQuestionService examQuestionService;
    
    @RequestMapping("/add")
    public AjaxJson add(@RequestBody ExamQuestion examQuestion) {
        return examQuestionService.save(examQuestion) ? AjaxJson.getSuccess("添加成功") : AjaxJson.getError("添加失败");
    }
    
    @RequestMapping("/delete")
    public AjaxJson delete(@RequestParam Integer id) {
        return examQuestionService.removeById(id) ? AjaxJson.getSuccess("删除成功") : AjaxJson.getError("删除失败");
    }
    
    @RequestMapping("/update")
    public AjaxJson update(@RequestBody ExamQuestion examQuestion) {
        return examQuestionService.updateById(examQuestion) ? AjaxJson.getSuccess("修改成功") : AjaxJson.getError("修改失败");
    }
    
    @RequestMapping("/query")
    public AjaxJson query() {
        return AjaxJson.getPageData(examQuestionService.count(), examQuestionService.list());
    }
    
    @RequestMapping("/query/id")
    public AjaxJson query(@RequestParam Integer id) {
        return AjaxJson.getSuccessData(examQuestionService.getById(id));
    }
}