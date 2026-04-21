package com.showtime.screen_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.showtime.screen_service.entity.Screen;
@Repository
public interface ScreenRepository extends JpaRepository<Screen, Long> {

}
