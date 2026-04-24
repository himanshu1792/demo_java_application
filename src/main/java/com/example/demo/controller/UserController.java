package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * User REST endpoints — null-check pyramid and imperative null handling
 * that become Optional.map(...).orElse(...).
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    @Autowired
    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> findById(@PathVariable Long id) {
        User u = service.findById(id);
        if (u == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(u);
    }

    @GetMapping("/by-username")
    public ResponseEntity<User> findByUsername(@RequestParam String username) {
        User u = service.findByUsername(username);
        if (u == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(u);
    }

    @GetMapping("/active")
    public List<String> activeUsernames() {
        return service.activeUsernames();
    }

    @GetMapping("/count-by-role")
    public Integer countByRole(@RequestParam String role) {
        return service.countByRole(role);
    }

    @GetMapping("/describe/{id}")
    public String describe(@PathVariable Long id) {
        return service.describeUser(id);
    }
}
