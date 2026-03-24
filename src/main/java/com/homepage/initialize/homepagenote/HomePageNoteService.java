package com.homepage.initialize.homepagenote;

import com.homepage.initialize.exception.DuplicateHomePageNoteException;
import com.homepage.initialize.exception.MissingHomePageNoteException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class HomePageNoteService {

    private final HomePageNoteRepository homePageNoteRepository;

    @Autowired
    public HomePageNoteService(HomePageNoteRepository homePageNoteRepository) {
        this.homePageNoteRepository = homePageNoteRepository;
    }

    public List<HomePageNote> getHomePageNotes() {
        return homePageNoteRepository.findAll();
    }

    public void addNewHomePageNote(HomePageNote homePageNote) {
        Optional<HomePageNote> homePageNoteByNoteAndAuthor =
                homePageNoteRepository.findByNoteAndAuthor(homePageNote.getNote(), homePageNote.getAuthor());
        if (homePageNoteByNoteAndAuthor.isPresent()) {
            throw new DuplicateHomePageNoteException("A note with the same author and message already exists.");
        }
        homePageNoteRepository.save(homePageNote);
    }

    public void deleteHomePageNote(Long homePageNoteId) {
        HomePageNote note = homePageNoteRepository.findById(homePageNoteId)
                .orElseThrow(() -> new MissingHomePageNoteException(homePageNoteId));

        homePageNoteRepository.delete(note);
    }
}
