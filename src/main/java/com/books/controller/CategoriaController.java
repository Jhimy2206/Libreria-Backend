package com.books.controller;

import com.books.dto.CategoriaDTO;
import com.books.model.Categoria;
import com.books.service.ICategoriaService;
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
@RequestMapping("/categorias")
@RequiredArgsConstructor
public class CategoriaController {

    private final ICategoriaService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    // =====================================================
    // GET → obtener todas las categorías
    // =====================================================
    @GetMapping
    public ResponseEntity<List<CategoriaDTO>> findAll() throws Exception {
        List<CategoriaDTO> list = service.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(list);
    }

    // =====================================================
    // GET → obtener categoría por ID
    // =====================================================
    @GetMapping("/{id}")
    public ResponseEntity<CategoriaDTO> findById(@PathVariable("id") Integer id) throws Exception {
        CategoriaDTO dto = convertToDto(service.findById(id));
        return ResponseEntity.ok(dto);
    }

    // =====================================================
    // POST → registrar nueva categoría
    // =====================================================
    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody CategoriaDTO dto) throws Exception {
        Categoria obj = service.save(convertToEntity(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getIdCategoria())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // =====================================================
    // PUT → actualizar categoría
    // =====================================================
    @PutMapping("/{id}")
    public ResponseEntity<CategoriaDTO> update(
            @Valid @PathVariable("id") Integer id,
            @RequestBody CategoriaDTO dto) throws Exception {

        Categoria obj = service.update(convertToEntity(dto), id);
        return ResponseEntity.ok(convertToDto(obj));
    }

    // =====================================================
    // DELETE → eliminar categoría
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
    // PAGINACIÓN
    // =====================================================
    @GetMapping("/pageable")
    public ResponseEntity<Page<Categoria>> listPage(Pageable pageable) {
        Page<Categoria> page = service.listPage(pageable);
        return ResponseEntity.ok(page);
    }

    // =====================================================
    // Conversión Entity → DTO
    // =====================================================
    private CategoriaDTO convertToDto(Categoria obj) {
        return modelMapper.map(obj, CategoriaDTO.class);
    }

    // =====================================================
    // Conversión DTO → Entity
    // =====================================================
    private Categoria convertToEntity(CategoriaDTO dto) {
        return modelMapper.map(dto, Categoria.class);
    }
}
