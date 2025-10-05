package com.wickhappenblog.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.wickhappenblog.blog.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
