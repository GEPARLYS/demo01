package com.example.demo.repository;

/**
 * @Author J
 * @Date 12/30/2025  5:49 PM
 * @Version 1.0
 */

import com.example.demo.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long>{
    List<User> findByNameContaining(String name);
}
