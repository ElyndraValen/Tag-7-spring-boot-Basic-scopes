package com.javafleet.scopes.model;

import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Person wie in den Vortagen (id, firstname, lastname, email),
 * ergänzt um createdBy/createdAt aus dem RequestContext (Blog Schritt 4.2).
 */
@Data
@NoArgsConstructor
public class Person {

    private Long id;
    private String firstname;
    private String lastname;
    private String email;
    private String createdBy;
    private LocalDateTime createdAt;

    public Person(String firstname, String lastname, String email) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
    }
}
