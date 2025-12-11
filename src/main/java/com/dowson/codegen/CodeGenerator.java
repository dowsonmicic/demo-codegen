package com.dowson.codegen;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.engine.VelocityTemplateEngine;
import lombok.extern.slf4j.Slf4j;

import java.util.Collections;
import java.util.Scanner;

/**
 * MyBatis-Plus 代码生成器封装
 * 根据指定的模块输出路径、父包名与表列表，生成标准分层代码：
 * entity/service/service.impl/mapper/mapper.xml/controller。
 * 默认启用 Lombok、REST 风格控制器、逻辑删除与乐观锁字段命名约定。
 */
@Slf4j
public class CodeGenerator {

        /**
         * 执行代码生成
         * 
         * @param projectModule 目标模块名（用于计算输出目录）
         * @param parentPackage 父包名（如 com.example.demo）
         * @param tables        逗号分隔的待生成表（会自动去除前缀 t_、sys_）
         * @param url           数据库连接 URL
         * @param username      数据库用户名
         * @param password      数据库密码
         */
        public static void generate(String projectModule, String parentPackage, String tables,
                        String url, String username, String password) {
                String projectPath = System.getProperty("user.dir") + "/" + projectModule;
                log.info("生成路径: {}", projectPath);
                FastAutoGenerator.create(url, username, password)
                                .globalConfig(builder -> builder.author("Dowson")
                                                .outputDir(projectPath + "/src/main/java").disableOpenDir())
                                .packageConfig(builder -> builder.parent(parentPackage)
                                                .entity("entity").service("service").serviceImpl("service.impl")
                                                .mapper("mapper").xml("mapper.xml").controller("controller")
                                                .pathInfo(Collections.singletonMap(OutputFile.xml,
                                                                projectPath + "/src/main/resources/mapper")))
                                .strategyConfig(builder -> {
                                        builder.addInclude(tables.split(",")).addTablePrefix("t_", "sys_");
                                        builder.entityBuilder().enableLombok().enableTableFieldAnnotation()
                                                        .logicDeleteColumnName("deleted").versionColumnName("version")
                                                        .formatFileName("%s");
                                        builder.controllerBuilder().enableRestStyle().formatFileName("%sController");
                                        builder.serviceBuilder().formatServiceFileName("%sService")
                                                        .formatServiceImplFileName("%sServiceImpl");
                                        builder.mapperBuilder().formatMapperFileName("%sMapper")
                                                        .formatXmlFileName("%sMapper");
                                })
                                .templateEngine(new VelocityTemplateEngine())
                                .execute();
                log.info("代码生成完成");
        }
}
