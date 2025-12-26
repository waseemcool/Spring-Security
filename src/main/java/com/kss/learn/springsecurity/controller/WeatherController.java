package com.kss.learn.springsecurity.controller;

import com.kss.learn.springsecurity.entity.Weather;
import com.kss.learn.springsecurity.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    //@PreAuthorize("hasAuthority('WHEATHER_READ')")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @GetMapping("/getAllWeather")
    public List<Weather> getAllWeather() {
        return weatherService.getAllWeather();
    }

    //@PreAuthorize("hasAuthority('WHEATHER_WRITE')")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/saveWeather")
    public Weather saveWeather(@RequestBody Weather weather) {
        return weatherService.saveWeather(weather);
    }

    //@PreAuthorize("hasAuthority('WHEATHER_DELETE')")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/deleteWeatherByCity/{city}")
    public String deleteWeatherByCity(@PathVariable String city) {
        return weatherService.deleteWeatherByCity(city);
    }

}