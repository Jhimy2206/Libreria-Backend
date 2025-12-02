package com.books.service;

import com.books.model.Autor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IAutorService extends IGenericService<Autor,Integer>{
    Page<Autor> listPage(Pageable pageable);
}
