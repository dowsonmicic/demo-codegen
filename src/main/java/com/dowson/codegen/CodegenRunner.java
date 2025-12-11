package com.dowson.codegen;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * 应用启动后自动触发代码生成的命令行运行器
 * 通过配置项控制：
 * - codegen.enabled 启/停自动生成
 * - codegen.module / codegen.package / codegen.tables 指定生成目标
 * 数据源来自 spring.datasource.*，用于连接元数据库读取表结构。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CodegenRunner implements CommandLineRunner {

    @Value("${codegen.enabled:false}")
    private boolean enabled;

    @Value("${codegen.module:}")
    private String module;

    @Value("${codegen.package:}")
    private String parentPackage;

    @Value("${codegen.tables:}")
    private String tables;

    @Value("${spring.datasource.url}")
    private String url;

    @Value("${spring.datasource.username}")
    private String username;

    @Value("${spring.datasource.password}")
    private String password;

    /**
     * 应用启动后执行：当开启且参数完整时调用生成器
     */
    @Override
    public void run(String... args) {
        if (!enabled) {
            log.info("codegen.enabled=false，跳过自动生成。可在配置中开启或使用交互式运行。");
            return;
        }
        if (isBlank(module) || isBlank(parentPackage) || isBlank(tables)) {
            log.warn("codegen 参数不完整：module={}, package={}, tables={}", module, parentPackage, tables);
            return;
        }
        log.info("开始自动代码生成: module={}, package={}, tables={}", module, parentPackage, tables);
        CodeGenerator.generate(module, parentPackage, tables, url, username, password);
    }

    /**
     * 简单空白判断工具
     */
    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
