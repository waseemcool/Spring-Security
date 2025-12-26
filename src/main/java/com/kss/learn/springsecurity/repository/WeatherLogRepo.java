package com.kss.learn.springsecurity.repository;

import com.kss.learn.springsecurity.entity.WeatherLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WeatherLogRepo extends JpaRepository<WeatherLog, Long> {

}