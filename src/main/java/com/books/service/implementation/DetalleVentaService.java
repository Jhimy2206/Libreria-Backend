package com.books.service.implementation;

import com.books.model.DetalleVenta;
import com.books.repository.IGenericRepository;
import com.books.repository.IDetalleVentaRepository;
import com.books.service.IDetalleVentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DetalleVentaService extends GenericService<DetalleVenta, Integer> implements IDetalleVentaService {

    private final IDetalleVentaRepository repo;

    @Override
    protected IGenericRepository<DetalleVenta, Integer> getRepo() {
        return repo;
    }

    @Override
    public Page<DetalleVenta> listPage(Pageable pageable) {return repo.findAll(pageable);}
}
