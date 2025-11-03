package library.controller;


import library.entity.Category;
import library.service.CategoryService;
import library.repository.CategoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService service;
    private final CategoryRepository categoryRepository;

    public CategoryController(CategoryService service, CategoryRepository categoryRepository) {
        this.service = service;
        this.categoryRepository = categoryRepository;
    }

    @GetMapping
    public List<Category> getAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Category> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Category> create(@RequestBody Category category) {
        return ResponseEntity.ok(service.save(category));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> update(@PathVariable Long id, @RequestBody Category category) {
        return ResponseEntity.ok(service.update(id, category));
    }

    // Silme kontrolü (Kategoriye bağlı kitap varsa silme)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        Category category = service.findById(id);
        if (category.getBooks() != null && !category.getBooks().isEmpty()) {
            return ResponseEntity.badRequest().body("❌ Bu kategoriye bağlı kitaplar var, silinemez!");
        }
        service.delete(id);
        return ResponseEntity.ok("✅ Kategori başarıyla silindi.");
    }
}

