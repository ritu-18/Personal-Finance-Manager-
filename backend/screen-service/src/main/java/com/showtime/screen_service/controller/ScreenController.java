package com.showtime.screen_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.showtime.screen_service.entity.Screen;
import com.showtime.screen_service.service.ScreenService;

@RestController
@RequestMapping("/screen")
public class ScreenController {
	
	@Autowired
    private ScreenService screenService;

	@PostMapping("/addScreen")
    public Screen addScreen(@RequestBody Screen screen) {
        return screenService.addScreen(screen);
    }

}
