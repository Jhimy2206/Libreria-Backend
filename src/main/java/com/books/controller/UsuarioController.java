package com.books.controller;

import com.books.dto.UsuarioDTO;
import com.books.model.Usuario;
import com.books.service.IUsuarioService;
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
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final IUsuarioService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    // ========================================
    // GET → obtener todos los usuarios
    // ========================================
    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> findAll() throws Exception {
        List<UsuarioDTO> list = service.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
        return ResponseEntity.ok(list);
    }

    // ========================================
    // GET → obtener usuario por ID
    // ========================================
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> findById(@PathVariable("id") Integer id) throws Exception {
        UsuarioDTO dto = convertToDto(service.findById(id));
        return ResponseEntity.ok(dto);
    }

    // ========================================
    // POST → guardar usuario
    // ========================================
    @PostMapping
    public ResponseEntity<UsuarioDTO> save(@Valid @RequestBody UsuarioDTO dto) throws Exception {
        Usuario obj = service.save(convertToEntity(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getIdUsuario())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // ========================================
    // POST → registrar usuario (público)
    // ========================================
    @PostMapping("/registrar")
    public ResponseEntity<UsuarioDTO> registrar(@Valid @RequestBody UsuarioDTO dto) throws Exception {
        Usuario obj = service.save(convertToEntity(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getIdUsuario())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // ========================================
    // PUT → actualizar usuario
    // ========================================
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> update(
            @Valid @PathVariable("id") Integer id,
            @RequestBody UsuarioDTO dto) throws Exception {

        Usuario obj = service.update(convertToEntity(dto), id);
        return ResponseEntity.ok(convertToDto(obj));
    }

    // ========================================
    // DELETE → eliminar usuario
    // ========================================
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

    // ========================================
    // PAGINACIÓN
    // ========================================
    @GetMapping("/pageable")
    public ResponseEntity<Page<Usuario>> listPage(Pageable pageable) {
        Page<Usuario> page = service.listPage(pageable);
        return ResponseEntity.ok(page);
    }

    // ========================================
    // ENTITY → DTO
    // ========================================
    private UsuarioDTO convertToDto(Usuario obj) {
        return modelMapper.map(obj, UsuarioDTO.class);
    }

    // ========================================
    // DTO → ENTITY
    // ========================================
    private Usuario convertToEntity(UsuarioDTO dto) {
        return modelMapper.map(dto, Usuario.class);
    }
}
