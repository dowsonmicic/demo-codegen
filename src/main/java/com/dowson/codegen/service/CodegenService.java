package com.dowson.codegen.service;

import com.dowson.codegen.CodeGenerator;
import com.dowson.codegen.dto.CodegenRequestDto;
import com.dowson.codegen.vo.CodegenResultVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * 代码生成业务服务
 * 负责读取默认数据源配置，合并请求体覆盖参数并调用 CodeGenerator 执行生成；
 * 支持 dryRun（仅校验与返回结果，不实际写文件）。
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CodegenService {

    @Value("${spring.datasource.url}")
    private String defaultUrl;

    @Value("${spring.datasource.username}")
    private String defaultUsername;

    @Value("${spring.datasource.password}")
    private String defaultPassword;

    /**
     * 执行生成或干跑
     * 
     * @param dto 生成请求参数
     * @return 生成结果视图，包含输出路径/模块/包名/表数量/耗时/干跑标记
     */
    public CodegenResultVo run(CodegenRequestDto dto) {
        long start = System.currentTimeMillis();
        String url = dto.getUrl() != null && !dto.getUrl().isBlank() ? dto.getUrl() : defaultUrl;
        String username = dto.getUsername() != null && !dto.getUsername().isBlank() ? dto.getUsername()
                : defaultUsername;
        String password = dto.getPassword() != null && !dto.getPassword().isBlank() ? dto.getPassword()
                : defaultPassword;
        boolean dryRun = Boolean.TRUE.equals(dto.getDryRun());
        String projectPath = System.getProperty("user.dir") + "/" + dto.getModule();
        if (!dryRun) {
            CodeGenerator.generate(dto.getModule(), dto.getParentPackage(), dto.getTables(), url, username, password);
        } else {
            log.info("干跑: module={}, package={}, tables={}", dto.getModule(), dto.getParentPackage(), dto.getTables());
        }
        long timeMs = System.currentTimeMillis() - start;
        int tableCount = dto.getTables().split(",").length;
        return CodegenResultVo.builder()
                .outputPath(projectPath)
                .module(dto.getModule())
                .parentPackage(dto.getParentPackage())
                .tableCount(tableCount)
                .timeMs(timeMs)
                .dryRun(dryRun)
                .build();
    }
}
