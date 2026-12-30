package com.tushar.expense_splitter.repository;

import com.tushar.expense_splitter.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
