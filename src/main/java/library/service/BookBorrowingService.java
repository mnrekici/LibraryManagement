package library.service;

import library.entity.BookBorrowing;
import java.util.List;

public interface BookBorrowingService {
    BookBorrowing save(BookBorrowing bookBorrowing);
    BookBorrowing update(Long id, BookBorrowing bookBorrowing);
    void delete(Long id);
    List<BookBorrowing> findAll();
    BookBorrowing findById(Long id);
}
