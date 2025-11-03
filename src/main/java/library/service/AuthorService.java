package library.service;

import library.entity.Author;
import java.util.List;

public interface AuthorService {
    Author save(Author author);
    Author update(Long id, Author author);
    void delete(Long id);
    List<Author> findAll();
    Author findById(Long id);
}
