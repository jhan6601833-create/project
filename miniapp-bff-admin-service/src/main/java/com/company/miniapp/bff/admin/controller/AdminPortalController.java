package com.company.miniapp.bff.admin.controller;

import com.company.miniapp.bff.admin.service.AdminPortalService;
import com.company.miniapp.bff.common.api.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminPortalController {

    private final AdminPortalService adminPortalService;

    public AdminPortalController(AdminPortalService adminPortalService) {
        this.adminPortalService = adminPortalService;
    }

    @GetMapping("/dashboard")
    public ApiResponse<String> dashboard() {
        return ApiResponse.success(adminPortalService.dashboardSummary());
    }
}
