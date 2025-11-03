package library.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String description;

    // Bir kategori birden fazla kitabı içerebilir,
    // Bir kitap da birden fazla kategoriye ait olabilir (Many-to-Many)
    @ManyToMany(mappedBy = "categories")
    private Set<Book> books;
}
