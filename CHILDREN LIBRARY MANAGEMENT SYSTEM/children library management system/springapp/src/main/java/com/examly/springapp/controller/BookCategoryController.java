package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryService service;

    @PostMapping
    public ResponseEntity<BookCategory> create(
            @RequestBody(required = false) BookCategory category) {

        if (category == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.save(category));
    }

    @GetMapping
    public ResponseEntity<List<BookCategory>> getAll() {
        List<BookCategory> list = service.findAll();
        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<BookCategory> category = service.findById(id);
        if (category.isPresent()) {
            return ResponseEntity.ok(category.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book category not found");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> update(
            @PathVariable Long id,
            @RequestBody BookCategory category) {

        return ResponseEntity.ok(service.update(id, category));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getAllPaginated(
            @PathVariable int page, 
            @PathVariable int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BookCategory> categories = service.findAll(pageable);
        return ResponseEntity.ok(categories);
    }
}
