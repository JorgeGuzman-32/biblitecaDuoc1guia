package com.example.biblitecaDuoc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.biblitecaDuoc.model.Libro;
import com.example.biblitecaDuoc.service.LibroService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("api/v1/libros")

public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public List<Libro> listaLibros(){
        return libroService.geLibros();
    }

    @PostMapping
    public Libro agregaLibro(@RequestBody Libro libro){
        return libroService.saveLibro(libro);

    }

    @PutMapping({id})
    public Libro actualizaLibro (@PathVariable int id, @RequestBody Libro libro){
        //El id lo usaremos mas adelante
        return libroService.updateLibro(libro);
    }

    @DeleteMapping({id})
    public String eliminarLibro(@PathVariable int id) {
        return libroService.deleteLibro(id);
    }
}
