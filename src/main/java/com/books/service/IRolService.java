package com.books.service;


import com.books.model.Rol;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IRolService extends IGenericService <Rol, Integer> {

    Page<Rol> listPage(Pageable pageable);
}
