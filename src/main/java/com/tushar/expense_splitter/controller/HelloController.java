package com.tushar.expense_splitter.controller;

import com.tushar.expense_splitter.model.User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Expense Splitter is running";
    }

    @GetMapping("/about")
    public String about() {
        return "Made by Tushar";
    }

    @GetMapping("/add")
    public int add(@RequestParam int a, @RequestParam int b) {
        return a + b;
    }

    @GetMapping("/split")
    public int split(@RequestParam int total, @RequestParam int people) {
        return total / people;
    }

    @GetMapping("/user")
    public User getUser() {
        return new User(1L, "Tushar", "abs@mail.com");
    }
}
