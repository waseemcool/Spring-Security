package com.kss.learn.springsecurity.controller;

import com.kss.learn.springsecurity.entity.WeatherLog;
import com.kss.learn.springsecurity.service.WeatherLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/weatherLog")
public class WeatherLogController {

    @Autowired
    private WeatherLogService weatherLogService;

    @GetMapping("/{id}")
    public WeatherLog getWeatherLog(@PathVariable Long id) {
        return weatherLogService.getLogById(id);
    }

    @PostMapping
    public WeatherLog addWeatherLog(@RequestBody WeatherLog log, Principal principal) {
        log.setPerformedBy(principal.getName());
        log.setTimestamp(LocalDateTime.now());
        return weatherLogService.createLog(log);
    }

}