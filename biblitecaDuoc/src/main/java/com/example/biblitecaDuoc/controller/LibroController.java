package com.example.biblitecaDuoc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblitecaDuoc.model.Libro;
import com.example.biblitecaDuoc.service.LibroService;

s

@RestController
@RequestMapping("api/v1/libros")

public class LibroController {
    @Autowired
    private LibroService libroService;


    //Lista todos los libros
    @GetMapping
    public List<Libro> listaLibros(){
        return libroService.getLibros();
    }
    
    //Lista libro por id
    @GetMapping("{id}")
    public Libro listaLibroId(@PathVariable("id") int id) {
        return libroService.getLibroId(id);
    }

    //Lista libro por isbn
    @GetMapping("/isbn/{isbn}")
    public Libro listaLibroIsbn(@PathVariable("isbn") String isbn) {
        return libroService.getLibroIsbn(isbn);
    }

    //Agrega un libro
    @PostMapping
    public Libro agregaLibro(@RequestBody Libro libro){
        return libroService.saveLibro(libro);

    }

    //Actualiza un libro
    @PutMapping("{id}")
    public Libro actualizarLibro (@PathVariable("id") int id, @RequestBody Libro libro){
        libro.setId(id);
        return libroService.updateLibro(libro);
    }

    //elimina un libro
    @DeleteMapping("{id}")
    public String eliminarLibro(@PathVariable("id") int id) {
        return libroService.deleteLibro(id);
    }
}
 