package com.hxl.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
public class CommonController {
    @PostMapping("/upload")
    public Map<String, Object> upload(MultipartFile file) {
        String originalFilename = file.getOriginalFilename();
        String name = file.getName();
        System.out.println(originalFilename);
        System.out.println(name);

        return Map.of(
                "code", 1,
                "msg", "上传成功",
                "data", originalFilename
        );
    }
}
