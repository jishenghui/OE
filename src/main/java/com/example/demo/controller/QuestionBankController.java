package com.example.demo.controller;


import com.example.demo.entity.QuestionBank;
import com.example.demo.entity.User;
import com.example.demo.service.IQuestionBankService;
import com.example.demo.utils.AjaxJson;
import com.example.demo.utils.UserContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 * 题库表 前端控制器
 * </p>
 *
 * @author 
 * @since 2025-11-10
 */
@RestController
@RequestMapping("/question-bank")
public class QuestionBankController {
    
    @Autowired
    private IQuestionBankService questionBankService;
    
    @RequestMapping("/add")
    public AjaxJson add(QuestionBank questionBank) {
        return questionBankService.save(questionBank) ? AjaxJson.getSuccess("添加成功") : AjaxJson.getError("添加失败");
    }
    
    @RequestMapping("/delete")
    public AjaxJson delete(@RequestParam Integer id) {
        return questionBankService.removeById(id) ? AjaxJson.getSuccess("删除成功") : AjaxJson.getError("删除失败");
    }
    
    @RequestMapping("/update")
    public AjaxJson update(QuestionBank questionBank) {
        return questionBankService.updateById(questionBank) ? AjaxJson.getSuccess("修改成功") : AjaxJson.getError("修改失败");
    }
    
    @RequestMapping("/query")
    public AjaxJson query() {
        return AjaxJson.getPageData(questionBankService.count(), questionBankService.list());
    }
    
    @RequestMapping("/query/id")
    public AjaxJson query(@RequestParam Integer id) {
        return AjaxJson.getSuccessData(questionBankService.getById(id));
    }
    
    @RequestMapping("/updata/teacherId")
    public AjaxJson updataTeacherId(QuestionBank questionBank) {
        // 从线程中获取到用户信息user
        User user = UserContext.getCurrentUser();
        if(user==null||(user.getRoleId() != 1&&user.getRoleId() != 2)){
            return AjaxJson.getNotJur("权限不足");
        }else{
            Integer userId=user.getUserId();
            return questionBankService.updataTeacherId(questionBank,userId);
        }

    }
}