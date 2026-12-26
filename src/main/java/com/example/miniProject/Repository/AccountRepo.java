package com.example.miniProject.Repository;

import com.example.miniProject.UserEntity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepo extends JpaRepository <Account, Long> {

    Account findByUsername(String username);
}
