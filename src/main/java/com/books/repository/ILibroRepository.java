package com.books.repository;

import com.books.model.Libro;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ILibroRepository extends IGenericRepository<Libro,Integer>{

    @Query("SELECT l FROM Libro l WHERE l.autor.idAutor = :idAutor")
    List<Libro> findByAutorId(@Param("idAutor") Integer idAutor);

    @Query("SELECT l FROM Libro l WHERE l.categoria.idCategoria = :idCategoria")
    List<Libro> findByCategoriaId(@Param("idCategoria") Integer idCategoria);
}
