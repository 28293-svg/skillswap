package com.skillswap.repository;

import com.skillswap.model.AppUser;  // CHANGE: User → AppUser
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<AppUser, UUID> {
    // No changes needed to methods
}