package library.serviceimpl;

import library.entity.Book;
import library.repository.BookRepository;
import library.service.BookService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repo;

    public BookServiceImpl(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    public Book save(Book book) {
        return repo.save(book);
    }

    @Override
    public Book update(Long id, Book updated) {
        Book existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
        existing.setName(updated.getName());
        existing.setPublicationYear(updated.getPublicationYear());
        existing.setStock(updated.getStock());
        existing.setAuthor(updated.getAuthor());
        existing.setPublisher(updated.getPublisher());
        existing.setCategories(updated.getCategories());
        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Book> findAll() {
        return repo.findAll();
    }

    @Override
    public Book findById(Long id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
    }
}
