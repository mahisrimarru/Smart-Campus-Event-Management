package com.smartcampus.controller;

import com.smartcampus.entity.Category;
import com.smartcampus.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin
public class CategoryController {
    private final CategoryRepository categories;
    @GetMapping public List<Category> all(){return categories.findAll();}
    @PostMapping public Category create(@RequestBody Category category){return categories.save(category);}
    @PutMapping("/{id}") public Category update(@PathVariable Long id,@RequestBody Category category){category.setId(id);return categories.save(category);}
    @DeleteMapping("/{id}") public void delete(@PathVariable Long id){categories.deleteById(id);}
}
