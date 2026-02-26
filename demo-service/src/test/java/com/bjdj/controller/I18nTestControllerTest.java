package com.bjdj.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class I18nTestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void translatesToEnglish() throws Exception {
        mockMvc.perform(get("/i18n/demo").header("Language", "en"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Operation successful"));
    }

    @Test
    void translatesToTraditionalChinese() throws Exception {
        mockMvc.perform(get("/i18n/demo").header("Language", "zh_TW"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("操作成功"));
    }

    @Test
    void translatesWithParameters() throws Exception {
        mockMvc.perform(get("/i18n/demo").param("name", "张三").header("Language", "en"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Welcome, 张三"));
    }
}
