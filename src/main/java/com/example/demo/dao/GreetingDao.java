package com.example.demo.dao;

import org.springframework.stereotype.Repository;

/**
 * Dummy DAO — no real persistence, just returns canned values.
 */
@Repository
public class GreetingDao {

    public String findGreetingTemplate() {
        return "Hello, %s";
    }

    public String findFarewellTemplate() {
        return "Goodbye, %s";
    }
}
