package com.books.controller;

import com.books.dto.RolDTO;
import com.books.model.Rol;
import com.books.service.IRolService;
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

@RestController
@RequestMapping("/roles")
@RequiredArgsConstructor
public class RolController {

    private final IRolService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    // ================================
    // GET → obtener todos
    // ================================
    @GetMapping
    public ResponseEntity<List<RolDTO>> findAll() throws Exception {
        List<RolDTO> list = service.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
        return ResponseEntity.ok(list);
    }

    // ================================
    // GET → obtener por ID
    // ================================
    @GetMapping("/{id}")
    public ResponseEntity<RolDTO> findById(@PathVariable("id") Integer id) throws Exception {
        RolDTO obj = convertToDto(service.findById(id));
        return ResponseEntity.ok(obj);
    }

    // ================================
    // POST → guardar
    // ================================
    @PostMapping
    public ResponseEntity<RolDTO> save(@Valid @RequestBody RolDTO dto) throws Exception {
        Rol obj = service.save(convertToEntity(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getIdRol())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // ================================
    // PUT → actualizar
    // ================================
    @PutMapping("/{id}")
    public ResponseEntity<RolDTO> update(@Valid @PathVariable("id") Integer id, @RequestBody RolDTO dto)throws Exception {

        Rol obj = service.update(convertToEntity(dto), id);
        return ResponseEntity.ok(convertToDto(obj));
    }

    // ================================
    // DELETE → eliminar
    // ================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ================================
    // PAGINACIÓN
    // ================================
    @GetMapping("/pageable")
    public ResponseEntity<Page<Rol>> listPage(Pageable pageable) {
        Page<Rol> page = service.listPage(pageable);
        return ResponseEntity.ok(page);
    }

    // ================================
    // Mapear ENTITY → DTO
    // ================================
    private RolDTO convertToDto(Rol obj) {
        return modelMapper.map(obj, RolDTO.class);
    }

    // ================================
    // Mapear DTO → ENTITY
    // ================================
    private Rol convertToEntity(RolDTO dto) {
        return modelMapper.map(dto, Rol.class);
    }
}
