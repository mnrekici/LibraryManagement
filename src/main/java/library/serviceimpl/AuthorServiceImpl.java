package library.serviceimpl;

import library.entity.Author;
import library.repository.AuthorRepository;
import library.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository repo;

    public AuthorServiceImpl(AuthorRepository repo) {
        this.repo = repo;
    }

    @Override
    public Author save(Author author) {
        return repo.save(author);
    }

    @Override
    public Author update(Long id, Author updated) {
        Author existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
        existing.setName(updated.getName());
        existing.setBirthDate(updated.getBirthDate());
        existing.setCountry(updated.getCountry());
        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Author> findAll() {
        return repo.findAll();
    }

    @Override
    public Author findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Author not found"));
    }
}
