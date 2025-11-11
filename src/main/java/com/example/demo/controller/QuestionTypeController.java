package com.example.demo.controller;


import com.example.demo.entity.QuestionType;
import com.example.demo.service.IQuestionTypeService;
import com.example.demo.utils.AjaxJson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 题目类型表 前端控制器
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/question-type")
public class QuestionTypeController {
    
    @Autowired
    private IQuestionTypeService questionTypeService;
    
    @RequestMapping("/add")
    public AjaxJson add(@RequestBody QuestionType questionType) {
        return questionTypeService.save(questionType) ? AjaxJson.getSuccess("添加成功") : AjaxJson.getError("添加失败");
    }
    
    @RequestMapping("/delete")
    public AjaxJson delete(@RequestParam Integer id) {
        return questionTypeService.removeById(id) ? AjaxJson.getSuccess("删除成功") : AjaxJson.getError("删除失败");
    }
    
    @RequestMapping("/update")
    public AjaxJson update(@RequestBody QuestionType questionType) {
        return questionTypeService.updateById(questionType) ? AjaxJson.getSuccess("修改成功") : AjaxJson.getError("修改失败");
    }
    
    @RequestMapping("/query")
    public AjaxJson query() {
        return AjaxJson.getPageData(questionTypeService.count(), questionTypeService.list());
    }
    
    @RequestMapping("/query/id")
    public AjaxJson query(@RequestParam Integer id) {
        return AjaxJson.getSuccessData(questionTypeService.getById(id));
    }
}