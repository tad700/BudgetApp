package com.tad700.BudgetApp.repositories;

import com.tad700.BudgetApp.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository  extends JpaRepository<Long, User> {
    Optional<User> findByUsername(String username);
}
