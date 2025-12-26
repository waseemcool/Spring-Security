package com.kss.learn.springsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {

    @GetMapping("/getHealth")
    public String getHealth() {
        return "Healthy";
    }

}
