package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {
    
    @Autowired
    private BookRepo repo;
    
    @Override
    public Book save(Book book) {
        return repo.save(book);
    }
    
    @Override
    public List<Book> findAll() {
        return repo.findAll();
    }
    
    @Override
    public Optional<Book> findById(Long id) {
        return repo.findById(id);
    }
    
    @Override
    public Book update(Long id, Book book) {
        Book existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setAvailable(book.getAvailable());
        existing.setBookCategory(book.getBookCategory());
        return repo.save(existing);
    }
    
    @Override
    public List<Book> findByCategory(String categoryName) {
        return repo.findByBookCategory_CategoryName(categoryName);
    }
    
    @Override
    public List<Book> findByTitle(String title) {
        return repo.findByTitle(title);
    }
}
