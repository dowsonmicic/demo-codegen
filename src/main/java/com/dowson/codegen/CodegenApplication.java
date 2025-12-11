package com.dowson.codegen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * demo-codegen 应用启动类
 * 提供 Web 接口与命令行 Runner 两种触发方式。
 */
@SpringBootApplication
public class CodegenApplication {
    public static void main(String[] args) {
        SpringApplication.run(CodegenApplication.class, args);
    }
}
