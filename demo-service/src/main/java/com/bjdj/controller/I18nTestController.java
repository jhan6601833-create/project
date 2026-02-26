package com.bjdj.controller;

import static com.bjdj.enums.BizErrorCodeEnum.INSUFFICIENT_STOCK;

import com.bjdj.api.Result;
import com.bjdj.base.i18n.I18nUtil;
import com.bjdj.enums.BizErrorCodeEnum;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/i18n")
public class I18nTestController {

    @GetMapping("/demo")
    public Result<String> demo(@RequestParam(name = "name", required = false) String name) {
        String message = (name == null || name.isBlank()) ? "common.success" : "user.welcome";

        return Result.success(I18nUtil.get(message, name), "这是一个国际化测试接口，传入参数name可以测试不同的国际化消息");
    }

    @GetMapping("/demo2")
    public Result<String> demo2() {
        String msg = BizErrorCodeEnum.ORDER_NOT_FOUND.getMessage();
        System.out.println(">>> enum getMessage = [" + msg + "]");
        return Result.error(msg);
    }

    @GetMapping("/demo3")
    public Result<String> demo3() {
        String msg = INSUFFICIENT_STOCK.getMessage();
        System.out.println(">>> enum getMessage = [" + msg + "]");
        Result<String> result = Result.error(msg);
        return INSUFFICIENT_STOCK.toResult();
    }

    @GetMapping("/exception")
    public Result<String> exception() {
        throw new RuntimeException("这是一个测试异常");
    }
}
