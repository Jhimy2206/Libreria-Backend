package com.books.service;

import com.books.model.DetalleVenta;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IDetalleVentaService extends IGenericService<DetalleVenta,Integer> {

    Page<DetalleVenta> listPage(Pageable pageable);
}
