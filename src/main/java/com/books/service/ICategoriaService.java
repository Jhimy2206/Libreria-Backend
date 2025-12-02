package com.books.service;

import com.books.model.Categoria;
import com.books.model.DetalleVenta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICategoriaService extends IGenericService<Categoria,Integer> {

    Page<Categoria> listPage(Pageable pageable);
}
