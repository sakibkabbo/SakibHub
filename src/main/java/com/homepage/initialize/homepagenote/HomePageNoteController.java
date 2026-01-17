package com.homepage.initialize.homepagenote;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/homepagenotes")
public class HomePageNoteController {

    private final HomePageNoteService homePageNoteService;

    @Autowired
    public HomePageNoteController(HomePageNoteService homePageNoteService) {
        this.homePageNoteService = homePageNoteService;
    }

    @GetMapping
    public List<HomePageNote> hello() {
        return homePageNoteService.getStudents();
    }
}
