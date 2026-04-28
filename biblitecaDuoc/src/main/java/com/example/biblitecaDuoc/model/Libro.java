package com.example.biblitecaDuoc.model;
//import io.micrometer.common.lang.NonNull;
//import lombok.AllArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
import lombok.Data;
//import lombok.EqualsAndHashCode;
//import lombok.Getter;
import lombok.NoArgsConstructor;
//import lombok.RequiredArgsConstructor;
//import lombok.Setter;
//import lombok.ToString;

@Data // Genera GETTER, SETTER, TOSTRING , EQUAL, HASHCODE Y UN CONTRUCTOR CON LOS CAMPOS REQUERIDOS. NO USAGES
//@AllArgsConstructor // Genera un constructor con todos los campos
@NoArgsConstructor // Genera un constructor con todos los campos


public class Libro {

    private int id;
    private String isbn;
    private String titulo;
    private String editorial;
    private int fechaPublicacion;
    private String autor;


    //Construtor sin parametros
    public Libro(String autor) {
        this.autor = autor;
    }

    //contructor con parametros
    public Libro(int id, String isbn, String titulo, String editorial, int fechaPublicacion, String autor) {
        this.id = id;
        this.isbn = isbn;
        this.titulo = titulo;
        this.editorial = editorial;
        this.fechaPublicacion = fechaPublicacion;
        this.autor = autor;
    }

}


 */
@Entity
@Table(name = "libros")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(unique = true, length = 15, nullable = false)
    private String isbn;

    @Column(length = 100, nullable = false)
    private String titulo;

    @Column(length = 50, nullable = false)
    private String editorial;

    @Column(name = "fecha_publicacion", nullable = false)
    private String fechaPublicacion;

    @Column(length = 50, nullable = false)
    private String autor;   

}


