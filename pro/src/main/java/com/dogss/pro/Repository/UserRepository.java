package com.dogss.pro.Repository;

import com.dogss.pro.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Find a user by username
    User findByUsername(String username);

    // Check if username already exists
    boolean existsByUsername(String username);
}
