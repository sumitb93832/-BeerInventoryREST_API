package src.application.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping(value = "/test", produces = {"application/json", "application/xml"})
    public String test(
            @RequestHeader(value = "Accept", required = false) String acceptHeader,
            @RequestHeader(value = "X-API-Version", required = false) String apiVersion
    ) {



        return "Hello" + "tests API requested format: " + acceptHeader + "Version: " + apiVersion;
    }
}