package cl.usm.libros.controllers;

import cl.usm.libros.services.librosServices;
import cl.usm.libros.entities.librosEntities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class librosControllers {
    @Autowired
    private librosServices librosServices;
    @GetMapping("/libros")
    public List<librosEntities> getLibros(){
        return librosServices.obtenertodo();
    }
    @PostMapping("/crearlibro")
    public ResponseEntity<?> postLibro(@RequestBody librosEntities librosEntities){

        librosServices.guardar(librosEntities);
        return ResponseEntity.status(201).body("Libro creado");
    }
}
