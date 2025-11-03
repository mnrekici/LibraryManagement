package library.serviceimpl;

import library.entity.Publisher;
import library.repository.PublisherRepository;
import library.service.PublisherService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PublisherServiceImpl implements PublisherService {

    private final PublisherRepository repo;

    public PublisherServiceImpl(PublisherRepository repo) {
        this.repo = repo;
    }

    @Override
    public Publisher save(Publisher publisher) {
        return repo.save(publisher);
    }

    @Override
    public Publisher update(Long id, Publisher updated) {
        Publisher existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Publisher not found"));
        existing.setName(updated.getName());
        existing.setAddress(updated.getAddress());
        existing.setEstablishmentYear(updated.getEstablishmentYear());
        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Publisher> findAll() {
        return repo.findAll();
    }

    @Override
    public Publisher findById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Publisher not found"));
    }
}
