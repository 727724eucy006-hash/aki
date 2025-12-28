package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.BookCategory;

public interface BookCategoryService {

    BookCategory save(BookCategory category);
    List<BookCategory> findAll();
    Optional<BookCategory> findById(Long id);
    BookCategory update(Long id, BookCategory category);
    Page<BookCategory> findAll(Pageable pageable);
}
