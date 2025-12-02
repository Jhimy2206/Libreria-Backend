package com.books.controller;

import com.books.dto.AutorDTO;
import com.books.model.Autor;
import com.books.service.IAutorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/autores")
@RequiredArgsConstructor
public class AutorController {

    private final IAutorService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    // =====================================================
    // GET → obtener todos los autores
    // =====================================================
    @GetMapping
    public ResponseEntity<List<AutorDTO>> findAll() throws Exception {
        List<AutorDTO> list = service.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(list);
    }

    // =====================================================
    // GET → obtener autor por ID
    // =====================================================
    @GetMapping("/{id}")
    public ResponseEntity<AutorDTO> findById(@PathVariable("id") Integer id) throws Exception {
        AutorDTO dto = convertToDto(service.findById(id));
        return ResponseEntity.ok(dto);
    }

    // =====================================================
    // POST → guardar un autor
    // =====================================================
    @PostMapping
    public ResponseEntity<AutorDTO> save(@Valid @RequestBody AutorDTO dto) throws Exception {
        Autor obj = service.save(convertToEntity(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getIdAutor())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // =====================================================
    // PUT → actualizar autor
    // =====================================================
    @PutMapping("/{id}")
    public ResponseEntity<AutorDTO> update(
            @Valid @PathVariable("id") Integer id,
            @RequestBody AutorDTO dto) throws Exception {

        Autor obj = service.update(convertToEntity(dto), id);
        return ResponseEntity.ok(convertToDto(obj));
    }

    // =====================================================
    // DELETE → eliminar autor
    // =====================================================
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

    // =====================================================
    // PAGINACIÓN → obtener autores por página
    // =====================================================
    @GetMapping("/pageable")
    public ResponseEntity<Page<Autor>> listPage(Pageable pageable) {
        Page<Autor> page = service.listPage(pageable);
        return ResponseEntity.ok(page);
    }

    // =====================================================
    // CONVERSIÓN: ENTITY → DTO
    // =====================================================
    private AutorDTO convertToDto(Autor obj) {
        return modelMapper.map(obj, AutorDTO.class);
    }

    // =====================================================
    // CONVERSIÓN: DTO → ENTITY
    // =====================================================
    private Autor convertToEntity(AutorDTO dto) {
        return modelMapper.map(dto, Autor.class);
    }
}

