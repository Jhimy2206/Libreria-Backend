package com.books.service.implementation;

import com.books.model.Autor;
import com.books.model.Libro;
import com.books.repository.IAutorRepository;
import com.books.repository.IGenericRepository;
import com.books.repository.ILibroRepository;
import com.books.service.IAutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AutorService extends GenericService<Autor, Integer> implements IAutorService {

    private final IAutorRepository repo;
    private final ILibroRepository libroRepo;

    @Override
    protected IGenericRepository<Autor, Integer> getRepo() {return repo;}

    @Override
    public void delete(Integer id) throws Exception {
        // Check if the autor has any libros
        List<Libro> libros = libroRepo.findByAutorId(id);
        if (!libros.isEmpty()) {
            throw new Exception("No se puede eliminar el autor porque tiene libros asociados.");
        }
        super.delete(id);
    }

    @Override
    public Page<Autor> listPage(Pageable pageable) {return repo.findAll(pageable);}
}
