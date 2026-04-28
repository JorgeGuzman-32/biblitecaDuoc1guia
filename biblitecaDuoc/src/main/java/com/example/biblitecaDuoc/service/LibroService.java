package com.example.biblitecaDuoc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblitecaDuoc.model.Libro;
import com.example.biblitecaDuoc.repository.LibroRepository;

import jakarta.transaction.Transactional;

/* 
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.yaml.snakeyaml.events.Event.ID;

import com.example.biblitecaDuoc.model.Libro;
import com.example.biblitecaDuoc.repository.LibroRepository;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;


    //Lista todos los libros
    public List<Libro> getLibros(){
        return libroRepository.obtenerLibros();
    }

    //Lista libro por id
    public Libro getLibroId(int id) {
        return libroRepository.buscarPorId(id);
    }

    //Lista libro por isbn
    public Libro getLibroIsbn(String isbn) {
        return libroRepository.buscarPorIsbn(isbn);
    }

    //agrega un libro
    public Libro saveLibro(Libro libro) {
        return libroRepository.guardaLibro(libro);

    }
    
    //actualiza un libro
    public Libro updateLibro(Libro libro){
        return libroRepository.actualizarLibro(libro);
    }

    //elimina un libro
    public String deleteLibro(int id){
        libroRepository.eliminarLibro(id);
        return "Producto eliminado";

    }   
}
*/

@Service
@Transactional

public class LibroService {
    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> findAll() {
        return libroRepository.findAll();
    }

    public Libro findById(long id) {
        return libroRepository.findById(id).get();
    }

    public Libro save(Libro libro) {
        return libroRepository.save(libro);     
    }

    public void deleteById(long id) {
        libroRepository.deleteById(id);
    }       
    
}
