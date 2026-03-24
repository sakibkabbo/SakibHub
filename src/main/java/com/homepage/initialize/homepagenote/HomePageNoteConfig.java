package com.homepage.initialize.homepagenote;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class HomePageNoteConfig {

    @Bean
    CommandLineRunner commandLineRunner(HomePageNoteRepository homePageNoteRepository){
        return args -> {
            HomePageNote note1 = new HomePageNote("Example note 1");
            HomePageNote note2 = new HomePageNote("Example note 2", "Tester 1");
            homePageNoteRepository.saveAll(List.of(note1, note2));
        };
    }

}
