package com.kss.learn.springsecurity.service;

import com.kss.learn.springsecurity.entity.Weather;
import com.kss.learn.springsecurity.repository.WeatherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class WeatherService {

    @Autowired
    WeatherRepo weatherRepo;

    public List<Weather> getAllWeather() {
        return weatherRepo.findAll();
    }

    public Weather saveWeather(Weather weather) {
        return weatherRepo.save(weather);
    }

    @Transactional
    public String deleteWeatherByCity(String city) {
        weatherRepo.deleteByCity(city);
        return "Weather Data removed from DB for City: " + city;
    }
}
