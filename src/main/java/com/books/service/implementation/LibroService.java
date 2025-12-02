package com.books.service.implementation;

import com.books.model.DetalleVenta;
import com.books.model.Libro;
import com.books.repository.IDetalleVentaRepository;
import com.books.repository.IGenericRepository;
import com.books.repository.ILibroRepository;
import com.books.service.ILibroService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LibroService extends GenericService<Libro, Integer> implements ILibroService {

    private final ILibroRepository repo;
    private final IDetalleVentaRepository detalleRepo;

    @Override
    protected IGenericRepository<Libro, Integer> getRepo() {return repo;}

    @Override
    public void delete(Integer id) throws Exception {
        // Check if the libro has any detalle_venta
        List<DetalleVenta> detalles = detalleRepo.findByLibroId(id);
        if (!detalles.isEmpty()) {
            throw new Exception("No se puede eliminar el libro porque tiene ventas asociadas.");
        }
        super.delete(id);
    }

    @Override
    public Page<Libro> listPage(Pageable pageable) {return repo.findAll(pageable);}
}
