package com.hxl.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;

@RestController
public class CommonController {
    @PostMapping("/upload")
    public Map<String, Object> upload(MultipartFile file) throws IOException {
        String originalFilename = file.getOriginalFilename();
        String name = file.getName();
        System.out.println(originalFilename);
        System.out.println(name);

        String uuid = UUID.randomUUID().toString();
        String path = "/Users/xlh/Documents/develop/qk-update/" + uuid + '_' + originalFilename;

        file.transferTo(new File(path));

        return Map.of(
                "code", 1,
                "msg", "上传成功",
                "data", path
        );
    }
}
