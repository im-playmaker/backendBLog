package com.wickhappenblog.blog.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wickhappenblog.blog.model.Category;
import com.wickhappenblog.blog.repository.CategoryRepository;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
private final CategoryRepository categoryRepository;

public CategoryController (CategoryRepository categoryRepository){
    this.categoryRepository = categoryRepository;
}

@GetMapping
public List<Category> getAllCategories(){
    return categoryRepository.findAll();
}

@PostMapping("/new")
public Category createCategory (@RequestBody Category cat){
     return categoryRepository.save(cat);
}

  @GetMapping("/{id}")
    public Category getCategory(@PathVariable Long id){
         return categoryRepository.findById(id).orElse(null);
    }

}
