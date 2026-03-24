package com.homepage.initialize.homepagenote;

import jakarta.persistence.*;

import static jakarta.persistence.GenerationType.SEQUENCE;

@Entity(name = "HomePageNote")
public class HomePageNote {

    @Id
    @SequenceGenerator(
            name = "homepage_note_sequence",
            sequenceName = "homepage_note_sequence",
            allocationSize = 1
    )
    @GeneratedValue(
            strategy = SEQUENCE,
            generator = "homepage_note_sequence"
    )
    @Column(
            name = "id",
            updatable = false
    )
    private long id;

    @Column(
            name = "note",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String note;

    @Column(
            name = "author",
            nullable = false,
            columnDefinition = "TEXT"
    )
    private String author;

    @Transient
    public int noteWordCount;

    public HomePageNote() {
    }

    public HomePageNote(String note) {
        this.note = note;
        this.author = "Anon";
    }

    public HomePageNote(String note, String author) {
        this.note = note;
        this.author = author;
    }

    public long getId() {
        return id;
    }

    public String getNote() {
        return note;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public int getNoteWordCount() {
        return note.split(" ").length;
    }

    public void setNoteWordCount(int noteCount) {
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    @Override
    public String toString() {
        return "HomePageNote{" +
                "id=" + id +
                ", note='" + note + '\'' +
                ", noteWordCount=" + noteWordCount +
                '}';
    }
}
