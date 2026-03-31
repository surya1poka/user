package com.myspace.diaspore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.myspace.diaspore.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}