package com.showtime.screen_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.showtime.screen_service.client.TheatreClient;
import com.showtime.screen_service.dto.TheatreDTO;
import com.showtime.screen_service.entity.Category;
import com.showtime.screen_service.entity.Screen;
import com.showtime.screen_service.repository.ScreenRepository;

@Service
public class ScreenService {
	@Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private TheatreClient theatreClient;
    
    public Screen addScreen(Screen screen) {

        // Validate theatre exists
        TheatreDTO theatre = theatreClient.getTheatreById(screen.getTid());

        if (theatre == null) {
            throw new RuntimeException("Theatre not found");
        }

        // IMPORTANT FIX
        if (screen.getCategory() != null) {
            for (Category category : screen.getCategory()) {
                category.setScreen(screen);
            }
        }

        return screenRepository.save(screen);
    }
}
