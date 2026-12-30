package com.tushar.expense_splitter.repository;

import com.tushar.expense_splitter.model.Group;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GroupRepository extends JpaRepository<Group, Long> {
}
