package com.books.repository;

import com.books.model.Usuario;

public interface IUsuarioRepository extends IGenericRepository<Usuario, Integer>{

    Usuario findOneByEmail(String email);
}
