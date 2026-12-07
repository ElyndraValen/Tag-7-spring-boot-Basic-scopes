package com.javafleet.scopes.service;

import com.javafleet.scopes.model.Person;
import jakarta.annotation.PostConstruct;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Singleton (Default): EINE Personen-Liste für alle User (Blog Schritt 2.3 / 4.2).
 * RequestContext und ApplicationStatistics werden als Proxy bzw. Bean injiziert.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PersonService {

    private final RequestContext requestContext;  // Proxy!
    private final ApplicationStatistics statistics;

    // thread-safe, weil sich alle Requests dieses Singleton teilen
    private final List<Person> persons = new CopyOnWriteArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    // Beispieldaten, damit der Favoriten-Test aus dem Blog (Person 1, 2, 3) sofort geht
    @PostConstruct
    public void init() {
        addPerson(new Person("Max", "Mustermann", "max.mustermann@example.com"));
        addPerson(new Person("Erika", "Musterfrau", "erika.musterfrau@example.com"));
        addPerson(new Person("Tom", "Miller", "tom.miller@example.com"));
    }

    public void addPerson(Person person) {
        person.setId(idCounter.getAndIncrement());
        persons.add(person);
    }

    public List<Person> getAllPersons() {
        return persons;
    }

    public Person createPerson(Person person) {
        log.info("Creating person in request: {}", requestContext.getRequestId());
        log.info("User: {}", requestContext.getUserName());

        person.setId(idCounter.getAndIncrement());
        person.setCreatedBy(requestContext.getUserName());
        person.setCreatedAt(requestContext.getRequestTime());

        persons.add(person);
        statistics.incrementPersonsCreated();
        return person;
    }
}
