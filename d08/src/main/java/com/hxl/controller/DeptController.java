package com.hxl.controller;

import com.hxl.entities.Result;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/depts")
public class DeptController {
    /*
        spring-web对参数的处理
        传参数方式
            1. 查询传参: ?k1=v1&k2=v2
                通过方法参数名接收
                    前后端参数同名: String 参数名
                    前后端参数不同名: @RequestParam("前端参数名") String 后端参数名
                参数默认值
                    @RequestParam(defaultValue = "10") Integer pageSize
                必传项
                    @RequestParam Integer page
                日期类型参数
                    LocalDateTime time
                        控制入参格式
                            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime time
                    LocalDate time
                    LocalTime time
            2. 路径传参: /v1/v2
            3. 请求体传参: {"name": "hxl", "age": 18}
     */
    @GetMapping
    public Result findAll(
            String name,
            Integer status,
            @RequestParam Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime time
    ) {
        // http://localhost:8080/depts?name=hxl&status=1&page=1&pageSize=10&time=2025-01-01%2020:10:00
        return new Result(
                200,
                "查询成功",
                name + " " + status + " " + page + " " + pageSize + " " + time
        );
    }
}
