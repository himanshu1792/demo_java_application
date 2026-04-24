package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * In-memory user store. Full of JDK 7 idioms that benefit from JDK 17:
 * - Double-brace initialization -> Map.of / List.of
 * - Iterator-based loops -> enhanced for / streams
 * - null returns -> Optional
 */
@Repository
public class InMemoryUserRepository {

    private final Map<Long, User> users;

    public InMemoryUserRepository() {
        // Double-brace initialization (anti-pattern, creates anonymous subclass) — should be Map.of
        this.users = new HashMap<Long, User>() {{
            put(1L, new User(1L, "alice", "alice@example.com", "ADMIN", true));
            put(2L, new User(2L, "bob", "bob@example.com", "USER", true));
            put(3L, new User(3L, "charlie", "charlie@example.com", "USER", false));
            put(4L, new User(4L, "dave", "dave@example.com", "USER", true));
            put(5L, new User(5L, "eve", "eve@example.com", "USER", true));
        }};
    }

    public User findById(Long id) {
        // Null return that callers have to null-check — should be Optional<User>
        Iterator<User> it = users.values().iterator();
        while (it.hasNext()) {
            User u = it.next();
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    }

    public List<User> findAll() {
        // Manual list build from map values
        List<User> result = new ArrayList<User>();
        Iterator<User> it = users.values().iterator();
        while (it.hasNext()) {
            result.add(it.next());
        }
        return result;
    }

    public List<User> findByRole(String role) {
        // Classic imperative filter — should be users.values().stream().filter(...).collect(...)
        List<User> result = new ArrayList<User>();
        for (int i = 0; i < findAll().size(); i++) {
            User u = findAll().get(i);
            if (u.getRole().equals(role)) {
                result.add(u);
            }
        }
        Collections.sort(result, new java.util.Comparator<User>() {
            @Override
            public int compare(User a, User b) {
                return a.getUsername().compareTo(b.getUsername());
            }
        });
        return result;
    }

    public boolean existsById(Long id) {
        return findById(id) != null;
    }
}
