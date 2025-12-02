package com.books.service;

import com.books.model.Libro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ILibroService extends IGenericService<Libro, Integer> {

    Page<Libro> listPage(Pageable pageable);

}

