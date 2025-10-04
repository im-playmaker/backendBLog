package com.wickhappenblog.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wickhappenblog.blog.model.Post;

public interface PostRepository extends JpaRepository<Post, Long> {}
