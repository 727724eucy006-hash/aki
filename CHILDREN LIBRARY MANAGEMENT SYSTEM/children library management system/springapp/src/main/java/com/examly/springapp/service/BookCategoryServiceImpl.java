package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo repo;

    @Override
    public BookCategory save(BookCategory category) {
        return repo.save(category);
    }

    @Override
    public List<BookCategory> findAll() {
        return repo.findAll();
    }

    @Override
    public Optional<BookCategory> findById(Long id) {
        return repo.findById(id);
    }

    @Override
    public BookCategory update(Long id, BookCategory category) {
        BookCategory existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book category not found"));
        existing.setCategoryName(category.getCategoryName());
        return repo.save(existing);
    }
    
    @Override
    public Page<BookCategory> findAll(Pageable pageable) {
        return repo.findAll(pageable);
    }
}
