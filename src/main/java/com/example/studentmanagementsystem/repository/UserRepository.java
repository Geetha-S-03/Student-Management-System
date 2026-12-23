package com.example.studentmanagementsystem.repository;

import com.example.studentmanagementsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    //Login time check the User present in db or not
    Optional<User> findByUsername(String username);
    /*Optional<User>  ---> The username may found or not found in the db
    to avoid the NullPointerException we have use this*/

}