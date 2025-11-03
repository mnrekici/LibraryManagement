package library.controller;

import library.entity.BookBorrowing;
import library.service.BookBorrowingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/borrowings")
public class BookBorrowingController {

    private final BookBorrowingService service;

    public BookBorrowingController(BookBorrowingService service) {
        this.service = service;
    }

    @GetMapping
    public List<BookBorrowing> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookBorrowing> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<BookBorrowing> create(@RequestBody BookBorrowing borrowing) {
        return ResponseEntity.ok(service.save(borrowing));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookBorrowing> update(@PathVariable Long id, @RequestBody BookBorrowing borrowing) {
        return ResponseEntity.ok(service.update(id, borrowing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // 📅 Özel endpoint: Kitap iade edildiğinde returnDate güncelle
    @PutMapping("/{id}/return")
    public ResponseEntity<BookBorrowing> returnBook(@PathVariable Long id) {
        BookBorrowing borrowing = service.findById(id);
        borrowing.setReturnDate(LocalDate.now());
        return ResponseEntity.ok(service.update(id, borrowing));
    }
}

