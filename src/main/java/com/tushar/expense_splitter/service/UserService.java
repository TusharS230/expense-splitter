package com.tushar.expense_splitter.service;

import com.tushar.expense_splitter.dto.UserPatchRequest;
import com.tushar.expense_splitter.dto.UserRequest;
import com.tushar.expense_splitter.exception.UserNotFoundException;
import com.tushar.expense_splitter.model.User;
import com.tushar.expense_splitter.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public long getUsersCount() {
        return userRepository.count();
    }

    public User saveUser(UserRequest request) {
        User user = new User(null, request.name(), request.email());
        return userRepository.save(user);
    }

    public User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    public void deleteUserById(Long id) {
        findUserById(id);
        userRepository.deleteById(id);
    }

    public User updateUser(Long id, UserRequest request) {
        User existing = findUserById(id);
        existing.setName(request.name());
        existing.setEmail(request.email());
        return userRepository.save(existing);
    }

    public User patchUser(Long id, UserPatchRequest request) {
        User existing = findUserById(id);

        if(request.name() != null) {
            existing.setName(request.name());
        }

        if(request.email() != null) {
            existing.setEmail(request.email());
        }

        return userRepository.save(existing);
    }
}
