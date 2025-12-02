package com.books.controller;

import com.books.dto.LibroDTO;
import com.books.model.Autor;
import com.books.model.Categoria;
import com.books.model.Libro;
import com.books.service.IAutorService;
import com.books.service.ICategoriaService;
import com.books.service.ILibroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/libros")
@RequiredArgsConstructor
public class LibroController {

    private final ILibroService service;
    private final IAutorService autorService;
    private final ICategoriaService categoriaService;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;
    // GET → obtener todos
    @GetMapping
    public ResponseEntity<List<LibroDTO>> findAll() throws Exception {
        List<LibroDTO> list = service.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
        return ResponseEntity.ok(list);
    }
    // GET → obtener por ID
    @GetMapping("/{id}")
    public ResponseEntity<LibroDTO> findById(@PathVariable("id") Integer id) throws Exception {
        LibroDTO obj = convertToDto(service.findById(id));
        return ResponseEntity.ok(obj);
    }
    // POST → guardar
    @PostMapping
    public ResponseEntity<LibroDTO> save(@Valid @RequestBody LibroDTO dto) throws Exception {
        Libro obj = service.save(convertToEntity(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getIdLibro())
                .toUri();

        return ResponseEntity.created(location).build();
    }
    // PUT → actualizar
    @PutMapping("/{id}")
    public ResponseEntity<LibroDTO> update(@Valid @PathVariable("id") Integer id, @RequestBody LibroDTO dto) throws Exception {

        Libro obj = service.update(convertToEntity(dto), id);
        return ResponseEntity.ok(convertToDto(obj));
    }
    // DELETE → eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception {
        try {
            service.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .header("X-Error-Message", e.getMessage())
                    .build();
        }
    }
    // PAGINACIÓN
    @GetMapping("/pageable")
    public ResponseEntity<Page<Libro>> listPage(Pageable pageable) {
        Page<Libro> page = service.listPage(pageable);
        return ResponseEntity.ok(page);
    }


    // CONVERTIR ENTITY → DTO
    private LibroDTO convertToDto(Libro obj) {return modelMapper.map(obj, LibroDTO.class);}

    // CONVERTIR DTO → ENTITY
    private Libro convertToEntity(LibroDTO dto) throws Exception {
        Libro libro = modelMapper.map(dto, Libro.class);

        // Set Autor
        Autor autor = autorService.findById(dto.getIdAutor());
        libro.setAutor(autor);

        // Set Categoria
        Categoria categoria = categoriaService.findById(dto.getIdCategoria());
        libro.setCategoria(categoria);

        return libro;
    }
}
