package cl.usm.libros.services;

import org.springframework.stereotype.Service;
import cl.usm.libros.entities.librosEntities;
import cl.usm.libros.Repositories.librosRepository;
import java.util.List;

@Service
public class librosServices {
    private final librosRepository librosRepository;


    public librosServices(librosRepository librosRepository) {
        this.librosRepository = librosRepository;
    }
    public List<librosEntities> obtenertodo(){
        return librosRepository.findAll();

    }
    public void guardar(librosEntities librosEntities){
        librosRepository.save(librosEntities);
    }
}
