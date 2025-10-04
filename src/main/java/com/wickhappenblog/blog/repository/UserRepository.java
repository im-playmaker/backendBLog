package com.wickhappenblog.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wickhappenblog.blog.model.User;

public interface UserRepository extends JpaRepository<User,Long> {
User findByUsername(String username);
}
