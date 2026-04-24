package com.example.demo.controller;

import com.example.demo.model.Message;
import com.example.demo.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class GreetingController {

    private final GreetingService greetingService;

    @Autowired
    public GreetingController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/greet/{name}")
    public Message greet(@PathVariable("name") String name) {
        return new Message(name, greetingService.greet(name));
    }

    @GetMapping("/farewell/{name}")
    public Message farewell(@PathVariable("name") String name) {
        return new Message(name, greetingService.farewell(name));
    }

    @PostMapping("/transform")
    public Message transform(@RequestBody Message request) {
        return new Message(request.getInput(), greetingService.transform(request.getInput()));
    }
}
