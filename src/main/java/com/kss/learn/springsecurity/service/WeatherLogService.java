package com.kss.learn.springsecurity.service;

import com.kss.learn.springsecurity.entity.WeatherLog;
import com.kss.learn.springsecurity.repository.WeatherLogRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Service;

@Service
public class WeatherLogService {

    @Autowired
    private WeatherLogRepo weatherLogRepository;

    @PostAuthorize("returnObject.performedBy == authentication.name")
    public WeatherLog getLogById(Long id) {
        return weatherLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Log not found"));
    }

    public WeatherLog createLog(WeatherLog log) {
        return weatherLogRepository.save(log);
    }

}