package cl.usm.libros.Repositories;
import cl.usm.libros.entities.librosEntities;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.MongoRepository;

@Repository
public interface librosRepository extends MongoRepository<librosEntities, String> {



}
