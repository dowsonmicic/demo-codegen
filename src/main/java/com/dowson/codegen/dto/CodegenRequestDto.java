package com.dowson.codegen.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 代码生成请求入参
 * 包含目标模块、父包名、待生成的表列表，以及可选的干跑与数据源覆盖字段。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CodegenRequestDto {
    @NotBlank(message = "module 不能为空")
    @Size(max = 64, message = "module 长度不能超过64")
    private String module;
    @NotBlank(message = "package 不能为空")
    @Size(max = 128, message = "package 长度不能超过128")
    private String parentPackage;
    @NotBlank(message = "tables 不能为空")
    @Size(max = 512, message = "tables 长度不能超过512")
    private String tables;
    private Boolean dryRun;
    private String url;
    private String username;
    private String password;
}
