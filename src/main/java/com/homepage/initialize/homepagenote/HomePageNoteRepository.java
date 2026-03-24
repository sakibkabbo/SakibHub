package com.homepage.initialize.homepagenote;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface HomePageNoteRepository extends JpaRepository<HomePageNote, Long> {

    @Query("SELECT note FROM HomePageNote note WHERE note.author = ?1")
    Optional<HomePageNote> findByAuthor(String author);

    @Query("SELECT note FROM HomePageNote note WHERE note.note = ?1")
    Optional<HomePageNote> findByNote(String note);

    @Query("SELECT note FROM HomePageNote note WHERE note.note = ?1 AND note.author = ?2")
    Optional<HomePageNote> findByNoteAndAuthor(String note, String author);
}
