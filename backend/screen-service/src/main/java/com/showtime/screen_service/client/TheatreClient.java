package com.showtime.screen_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.showtime.screen_service.dto.TheatreDTO;

@FeignClient(name = "theatre-service", url = "http://localhost:8081")
public interface TheatreClient {
	
	@GetMapping("/theatreAdmin/{tid}")
    TheatreDTO getTheatreById(@PathVariable Integer tid);
}
