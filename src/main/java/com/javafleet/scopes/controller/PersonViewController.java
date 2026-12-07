package com.javafleet.scopes.controller;

import com.javafleet.scopes.model.Person;
import com.javafleet.scopes.service.ApplicationStatistics;
import com.javafleet.scopes.service.PersonFavorites;
import com.javafleet.scopes.service.PersonService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * Personen-Liste mit Session-Favoriten (Blog Schritt 5.2).
 * Der Controller ist Singleton, PersonFavorites ein Session-Scoped Proxy.
 */
@Controller
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonViewController {

    private final PersonService personService;
    private final PersonFavorites favorites;  // Session-Scoped!
    private final ApplicationStatistics statistics;

    @GetMapping
    public String listPersons(Model model) {
        statistics.incrementRequests();
        List<Person> persons = personService.getAllPersons();

        model.addAttribute("persons", persons);
        model.addAttribute("favorites", favorites);  // Für Thymeleaf
        model.addAttribute("favoriteCount", favorites.getFavoriteCount());

        return "persons-list";
    }

    @PostMapping("/favorite/add")
    public String addToFavorites(@RequestParam Long personId) {
        favorites.addFavorite(personId);
        return "redirect:/persons";
    }

    @PostMapping("/favorite/remove")
    public String removeFromFavorites(@RequestParam Long personId) {
        favorites.removeFavorite(personId);
        return "redirect:/persons";
    }
}
