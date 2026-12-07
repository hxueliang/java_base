package com.hxl.controller;

import com.hxl.entities.Result;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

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
                格式
                    @XxxMapping("/{参数名1}/{参数名2}")
                    public void method(@PathVariable("参数名1") String 参数名1, @PathVariable("参数名2") String 参数名2)
                注意事项
                    1.路径参数必须使用@PathVariable注解标，否则，会以为是查询参数
                    2.路径参数都是必传项，否则路径不配置
                    3.如果是时间类型参数，需要使用@DateTimeFormat注解指定格式
            3. JSON格式参数: {"name": "hxl", "age": 18}
                对象JSON: 自定义一个和JSON格式一致的Java类，使用Java类接收
                    时间格式属性
                        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
                        private LocalDateTime createTime;
                数组JSON: 自定义一个和JSON格式一致的Java类，使用List<Java类>接收
                注意事项
                    1. JSON格式参数，需要使用@PostMapping注解
                    2. JSON格式参数，需要使用@RequestBody注解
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

    @DeleteMapping("/{id}")
    public Result deleteById(@PathVariable("id") String id) {
        // http://localhost:8080/depts/id
        return new Result(
                200,
                "删除成功",
                id
        );
    }

    @PostMapping()
    public Result add(@RequestBody Object json) {
        // http://localhost:8080/depts/id
        return new Result(
                200,
                "添加成功",
                json
        );
    }
}
