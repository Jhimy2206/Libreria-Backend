package com.books.repository;

import com.books.model.Venta;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IVentaRepository extends IGenericRepository<Venta,Integer>{

    @Query("SELECT v FROM Venta v WHERE v.usuario.idUsuario = :idUsuario")
    List<Venta> findByUsuarioId(@Param("idUsuario") Integer idUsuario);
}
