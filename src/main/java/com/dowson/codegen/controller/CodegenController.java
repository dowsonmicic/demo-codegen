package com.dowson.codegen.controller;

import com.dowson.codegen.dto.CodegenRequestDto;
import com.dowson.codegen.service.CodegenService;
import com.dowson.codegen.vo.CodegenResultVo;
import com.dowson.codegen.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 代码生成控制器
 * 提供两类接口：
 * 1) POST /codegen/run：执行代码生成，可通过 dryRun 实现仅校验不落盘
 * 2) GET /codegen/config：查看当前应用的 codegen 配置项
 * 入参使用 Spring Validator 注解进行约束校验，统一返回 Result 封装。
 */
@RestController
@RequestMapping("/codegen")
@Validated
@RequiredArgsConstructor
@Tag(name = "Codegen", description = "代码生成接口")
public class CodegenController {

    /** 业务服务，负责组织生成逻辑与返回结果 */
    private final CodegenService codegenService;

    /** 以下三项为 application-*.yml 中的演示默认配置 */
    @Value("${codegen.module:}")
    private String module;
    @Value("${codegen.package:}")
    private String parentPackage;
    @Value("${codegen.tables:}")
    private String tables;

    /**
     * 执行代码生成
     * - 当 {@code dto.dryRun=true} 时，仅进行参数校验与返回预期信息，不实际写入文件
     * - 数据源可通过请求体覆盖默认配置（url/username/password）
     * 
     * @param dto 生成请求参数（模块、父包、表名、是否干跑等）
     * @return 统一返回结果，包含输出路径、耗时、表数量等
     */
    @Operation(summary = "执行代码生成", description = "根据入参触发代码生成，支持干跑")
    @PostMapping("/run")
    public Result<CodegenResultVo> run(@Valid @RequestBody CodegenRequestDto dto) {
        return Result.success(codegenService.run(dto));
    }

    /**
     * 查看当前配置
     * 从应用配置中读取 codegen.module/package/tables 并返回
     * 
     * @return 统一返回结果，包含当前配置的三个关键项
     */
    @Operation(summary = "查看当前配置", description = "返回 application 配置中的 codegen 参数")
    @GetMapping("/config")
    public Result<Map<String, String>> config() {
        return Result.success(Map.of(
                "module", module,
                "package", parentPackage,
                "tables", tables));
    }
}
