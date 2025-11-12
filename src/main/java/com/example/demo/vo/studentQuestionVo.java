package com.example.demo.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.util.List;

/**
 * @Title: studentQuestionVo
 * @Author 纪圣辉
 * @Package com.example.demo.vo
 * @Date 2025/11/12 13:46
 * @description:
 */
@Data
public class studentQuestionVo {
    /**
     * 考试ID
     */
    private Integer examId;
    /**
     * 答题情况
     */
    private List<questionVo> questionVo;
    @Data
    public static class questionVo {
        private String answer;
        private Integer questionId;
    }
}
