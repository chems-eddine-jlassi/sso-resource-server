package com.makerlink.repositories;

import com.makerlink.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Integer> {

    Optional<User> findUsersByEmail (String email);
}
