package com.books.repository;


import com.books.model.DetalleVenta;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IDetalleVentaRepository extends IGenericRepository<DetalleVenta, Integer>{

    @Query("SELECT dv FROM DetalleVenta dv WHERE dv.libro.idLibro = :idLibro")
    List<DetalleVenta> findByLibroId(@Param("idLibro") Integer idLibro);
}
