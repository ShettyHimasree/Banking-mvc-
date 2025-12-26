package com.bankapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bankapp.entity.UserAccount;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserAccount,Long>{
    Optional<UserAccount> findByUsername(String username);
    Optional<UserAccount> findByAccountNumber(Long acc);
    boolean existsByUsername(String username);
    boolean existsByAccountNumber(Long accountNumber);

}
