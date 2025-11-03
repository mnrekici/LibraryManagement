package library.service;

import library.entity.Book;
import java.util.List;

public interface BookService {
    Book save(Book book);
    Book update(Long id, Book book);
    void delete(Long id);
    List<Book> findAll();
    Book findById(Long id);
}
