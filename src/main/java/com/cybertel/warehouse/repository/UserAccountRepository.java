package com.cybertel.warehouse.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cybertel.warehouse.model.UserAccount; 

import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByUsername(String username);
}
