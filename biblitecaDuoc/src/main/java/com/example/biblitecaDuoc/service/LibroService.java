package com.example.biblitecaDuoc.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.biblitecaDuoc.model.Libro;
import com.example.biblitecaDuoc.repository.LibroRepository;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> geLibros(){
        return libroRepository.obteneLibros();
    }

    public Libro saveLibro(Libro libro) {
        return libroRepository.guardaLibro(libro);

    }
    
    public Libro getLibroId(int id) {
        return libroRepository.buscarPorId(id);
    }

    public Libro updateLibro(Libro libro){
        return libroRepository.actualizaLibro(libro);
    }

    public String deleteLibro(int id){
        libroRepository.eliminarLibro(id);
        return "Producto eliminado";

    }

    
    
}
