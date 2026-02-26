package com.bjdj.controller;

import com.bjdj.api.Result;
import com.bjdj.dto.req.TestReq;
import com.bjdj.facade.TestServiceAFacade;
import com.bjdj.order.no.OrderNoGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private TestServiceAFacade testServiceA;

    @Autowired
    OrderNoGenerator orderNoGenerator;

    @GetMapping("/test")
    public Result<Long> test() {
        TestReq testReq = new TestReq();
        Long l = OrderNoGenerator.genOrderNo(1000L);
        // TestRes testRes = testServiceA.methodTest(testReq);
        return Result.ok(l);
    }
}
