package com.books.service;


import com.books.model.Usuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IUsuarioService extends IGenericService<Usuario, Integer>{

    Page<Usuario> listPage(Pageable pageable);
}
