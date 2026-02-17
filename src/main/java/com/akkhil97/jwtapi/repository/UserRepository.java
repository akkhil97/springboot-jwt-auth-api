package com.akkhil97.jwtapi.repository;
import com.akkhil97.jwtapi.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
public interface UserRepository
            extends JpaRepository<AppUser, Long> {

        Optional<AppUser> findByUsername(String username);
}
