package com.example.demo;

import com.example.demo.utils.BCryptUtil;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class DemoApplicationTests {

    @Test
    void contextLoads() {
        System.out.println(BCryptUtil.encode("admin"));
        System.out.println(BCryptUtil.encode("teacher"));
        System.out.println(BCryptUtil.encode("student"));
    }

}
