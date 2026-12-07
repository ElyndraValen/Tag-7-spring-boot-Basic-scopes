package com.javafleet.scopes.controller;

import com.javafleet.scopes.model.Person;
import com.javafleet.scopes.service.PersonService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST API Layer (Blog Schritt 1.5). POST nutzt createPerson() und damit den RequestContext.
 */
@RestController
@RequestMapping("/api/persons")
public class PersonApiController {

    @Autowired
    private PersonService personService;

    @GetMapping
    public List<Person> getAllPersons() {
        // REST-Controller-Aufgabe: JSON zurückgeben
        return personService.getAllPersons();
    }

    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        Person created = personService.createPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
