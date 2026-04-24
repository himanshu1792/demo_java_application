package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.InMemoryUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * User service with classic JDK 7 patterns.
 * Migration opportunities:
 * - Null returns -> Optional<User>
 * - Classic for loops -> Stream API
 * - Manual list building -> collectors
 */
@Service
public class UserService {

    private final InMemoryUserRepository repo;

    @Autowired
    public UserService(InMemoryUserRepository repo) {
        this.repo = repo;
    }

    public User findById(Long id) {
        return repo.findById(id); // returns null — should return Optional
    }

    public User findByUsername(String username) {
        // Imperative search — stream findFirst + Optional
        List<User> all = repo.findAll();
        for (int i = 0; i < all.size(); i++) {
            if (all.get(i).getUsername().equals(username)) {
                return all.get(i);
            }
        }
        return null;
    }

    public List<String> activeUsernames() {
        // for loop with filter + map — prime stream candidate
        List<String> result = new ArrayList<String>();
        for (User u : repo.findAll()) {
            if (u.isActive()) {
                result.add(u.getUsername());
            }
        }
        return result;
    }

    public int countByRole(String role) {
        int count = 0;
        for (User u : repo.findAll()) {
            if (u.getRole().equals(role)) {
                count++;
            }
        }
        return count;
    }

    public String describeUser(Long id) {
        User u = findById(id);
        // Verbose null check — replace with Optional.map / orElse
        if (u == null) {
            return "unknown user";
        }
        if (u.getRole() == null) {
            return u.getUsername() + " (no role)";
        }
        return u.getUsername() + " (" + u.getRole() + ")";
    }
}
