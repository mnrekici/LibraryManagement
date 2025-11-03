package library.serviceimpl;

import library.entity.BookBorrowing;
import library.repository.BookBorrowingRepository;
import library.service.BookBorrowingService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookBorrowingServiceImpl implements BookBorrowingService {

    private final BookBorrowingRepository repo;

    public BookBorrowingServiceImpl(BookBorrowingRepository repo) {
        this.repo = repo;
    }

    @Override
    public BookBorrowing save(BookBorrowing bookBorrowing) {
        return repo.save(bookBorrowing);
    }

    @Override
    public BookBorrowing update(Long id, BookBorrowing updated) {
        BookBorrowing existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("BookBorrowing not found"));
        existing.setBorrowerName(updated.getBorrowerName());
        existing.setBorrowingDate(updated.getBorrowingDate());
        existing.setReturnDate(updated.getReturnDate());
        existing.setBook(updated.getBook());
        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<BookBorrowing> findAll() {
        return repo.findAll();
    }

    @Override
    public BookBorrowing findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("BookBorrowing not found"));
    }
}
