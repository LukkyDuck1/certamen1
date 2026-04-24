package cl.usm.libros.entities;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "libros")
public class librosEntities {
    @Id
    private String id;
    private String titulo;
    private String autor;
    private String isbn;
    private int paginas;
    private String categoria;
}
