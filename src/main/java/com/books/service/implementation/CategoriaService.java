package com.books.service.implementation;

import com.books.model.Categoria;
import com.books.model.DetalleVenta;
import com.books.model.Libro;
import com.books.repository.IGenericRepository;
import com.books.repository.ICategoriaRepository;
import com.books.repository.ILibroRepository;
import com.books.service.ICategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService extends GenericService<Categoria, Integer> implements ICategoriaService {

    private final ICategoriaRepository repo;
    private final ILibroRepository libroRepo;

    @Override
    protected IGenericRepository<Categoria, Integer> getRepo() {return repo;}

    @Override
    public void delete(Integer id) throws Exception {
        // Check if the categoria has any libros
        List<Libro> libros = libroRepo.findByCategoriaId(id);
        if (!libros.isEmpty()) {
            throw new Exception("No se puede eliminar la categoría porque tiene libros asociados.");
        }
        super.delete(id);
    }

    @Override
    public Page<Categoria> listPage(Pageable pageable) {return repo.findAll(pageable);}
}
