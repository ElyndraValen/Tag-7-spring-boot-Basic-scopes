package com.javafleet.scopes.service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

/**
 * Session Scope (Blog Schritt 5.2): "Meine Personen"-Favoriten, eine Instanz pro User-Session.
 */
@Slf4j
@Component
@Scope(value = WebApplicationContext.SCOPE_SESSION,
       proxyMode = ScopedProxyMode.TARGET_CLASS)
public class PersonFavorites {

    private String sessionId;
    private final Set<Long> favoritePersonIds = new HashSet<>();

    @PostConstruct
    public void init() {
        this.sessionId = UUID.randomUUID().toString();
        log.info("Created PersonFavorites for session: {}", sessionId);
    }

    @PreDestroy
    public void cleanup() {
        log.info("Destroying PersonFavorites for session: {}", sessionId);
    }

    public void addFavorite(Long personId) {
        favoritePersonIds.add(personId);
        log.info("Session {}: Added person {} to favorites", sessionId, personId);
    }

    public void removeFavorite(Long personId) {
        favoritePersonIds.remove(personId);
        log.info("Session {}: Removed person {} from favorites", sessionId, personId);
    }

    public boolean isFavorite(Long personId) {
        return favoritePersonIds.contains(personId);
    }

    public Set<Long> getAllFavorites() {
        return new HashSet<>(favoritePersonIds);
    }

    public int getFavoriteCount() {
        return favoritePersonIds.size();
    }
}
