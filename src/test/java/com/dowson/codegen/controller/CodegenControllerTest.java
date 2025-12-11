package com.dowson.codegen.controller;

import com.dowson.codegen.dto.CodegenRequestDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CodegenControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void config_should_return_success() throws Exception {
        mockMvc.perform(get("/codegen/config"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.data.module").exists())
                .andExpect(jsonPath("$.data.package").exists())
                .andExpect(jsonPath("$.data.tables").exists());
    }

    @Test
    void run_should_validate_required_fields() throws Exception {
        mockMvc.perform(post("/codegen/run")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(400));
    }

    @Test
    void run_dry_should_return_result() throws Exception {
        CodegenRequestDto dto = CodegenRequestDto.builder()
                .module("test-demo")
                .parentPackage("com.dowson.testdemo")
                .tables("sys_user,sys_role")
                .dryRun(true)
                .build();
        mockMvc.perform(post("/codegen/run")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value(0))
                .andExpect(jsonPath("$.data.dryRun").value(true))
                .andExpect(jsonPath("$.data.tableCount").value(2));
    }
}
