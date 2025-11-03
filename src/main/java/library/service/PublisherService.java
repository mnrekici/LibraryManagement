package library.service;


import library.entity.Publisher;
import java.util.List;

public interface PublisherService {
    Publisher save(Publisher publisher);
    Publisher update(Long id, Publisher publisher);
    void delete(Long id);
    List<Publisher> findAll();
    Publisher findById(Long id);
}
