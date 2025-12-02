package com.books.service.implementation;

import com.books.model.Usuario;
import com.books.model.Venta;
import com.books.repository.IGenericRepository;
import com.books.repository.IVentaRepository;
import com.books.service.IVentaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VentaService extends GenericService<Venta, Integer> implements IVentaService {

    private final IVentaRepository repo;

    @Override
    protected IGenericRepository<Venta, Integer> getRepo() {
        return repo;
    }

    @Override
    public Venta save(Venta venta) throws Exception {
        // Set current date if not provided
        if (venta.getFecha() == null) {
            venta.setFecha(LocalDateTime.now());
        }

        // Set the venta reference in each detalle
        if (venta.getDetalle() != null) {
            venta.getDetalle().forEach(detalle -> detalle.setVenta(venta));
        }

        return super.save(venta);
    }

    @Override
    public Page<Venta> listPage(Pageable pageable) {return repo.findAll(pageable);}
}

