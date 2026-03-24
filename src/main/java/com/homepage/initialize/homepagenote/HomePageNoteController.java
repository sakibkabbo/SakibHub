package com.homepage.initialize.homepagenote;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "api/v1/homepagenotes")
public class HomePageNoteController {

    private final HomePageNoteService homePageNoteService;

    @Autowired
    public HomePageNoteController(HomePageNoteService homePageNoteService) {
        this.homePageNoteService = homePageNoteService;
    }

    @GetMapping
    public List<HomePageNote> displayHomePageNotes() {
        return homePageNoteService.getHomePageNotes();
    }

    @PostMapping
    public void postNewHomePageNote(@RequestBody HomePageNote homePageNote) {
        homePageNoteService.addNewHomePageNote(homePageNote);
    }

    @DeleteMapping(path = "{homePageNoteId}")
    public void deleteHomePageNoteById(@PathVariable("homePageNoteId") Long id) {
        homePageNoteService.deleteHomePageNote(id);
    }
}
