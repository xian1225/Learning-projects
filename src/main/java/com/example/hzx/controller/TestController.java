package com.example.hzx.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @RequestMapping("/test")
    public String test(){
        return "这是给前端的字符串数据";
    }
    @RequestMapping("/num")
    public int num(){
        return 12;
    }
    @RequestMapping("number")
    public int number(){
        return 358;
    }
}
