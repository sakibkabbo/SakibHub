package com.homepage.initialize.homepagenote;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class HomePageNoteService {

    @GetMapping
    public List<HomePageNote> getStudents() {
        return List.of(
                new HomePageNote(
                        1L,
                        "Note 1 Boiler"
                ),
                new HomePageNote(
                        2L,
                        "Note 2 Boiler"
                )
        );
    }
}
