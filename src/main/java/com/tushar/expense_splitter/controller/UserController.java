package com.tushar.expense_splitter.controller;

import com.tushar.expense_splitter.dto.UserPatchRequest;
import com.tushar.expense_splitter.dto.UserRequest;
import com.tushar.expense_splitter.model.User;
import com.tushar.expense_splitter.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/users/count")
    public long getCount() {
        return userService.getUsersCount();
    }

    @PostMapping("/users")
    public User addUser(@Valid @RequestBody UserRequest request) {
        return userService.saveUser(request);
    }

    @GetMapping("/users/{id}")
    public User getUser(@PathVariable Long id) {
        return userService.findUserById(id);
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUserById(id);
    }

    @PutMapping("/users/{id}")
    public User updateUser(@PathVariable Long id, @Valid @RequestBody UserRequest request) {
        return userService.updateUser(id, request);
    }

    @PatchMapping("/users/{id}")
    public User patchUser(@PathVariable Long id, @Valid @RequestBody UserPatchRequest request) {
        return userService.patchUser(id, request);
    }
}
