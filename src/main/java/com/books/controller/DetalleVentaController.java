package com.books.controller;

import com.books.dto.DetalleVentaDTO;
import com.books.model.DetalleVenta;
import com.books.service.IDetalleVentaService;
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
@RequestMapping("/detalle-ventas")
@RequiredArgsConstructor
public class DetalleVentaController {

    private final IDetalleVentaService service;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    // =====================================================
    // GET → obtener todos los detalles de venta
    // =====================================================
    @GetMapping
    public ResponseEntity<List<DetalleVentaDTO>> findAll() throws Exception {
        List<DetalleVentaDTO> list = service.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(list);
    }

    // =====================================================
    // GET → obtener detalle por ID
    // =====================================================
    @GetMapping("/{id}")
    public ResponseEntity<DetalleVentaDTO> findById(@PathVariable("id") Integer id) throws Exception {
        DetalleVentaDTO dto = convertToDto(service.findById(id));
        return ResponseEntity.ok(dto);
    }

    // =====================================================
    // POST → registrar un detalle de venta
    // =====================================================
    @PostMapping
    public ResponseEntity<Void> save(@Valid @RequestBody DetalleVentaDTO dto) throws Exception {
        DetalleVenta obj = service.save(convertToEntity(dto));

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getIdDetalleVenta())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // =====================================================
    // PUT → actualizar detalle de venta
    // =====================================================
    @PutMapping("/{id}")
    public ResponseEntity<DetalleVentaDTO> update(
            @Valid @PathVariable("id") Integer id,
            @RequestBody DetalleVentaDTO dto) throws Exception {

        DetalleVenta obj = service.update(convertToEntity(dto), id);
        return ResponseEntity.ok(convertToDto(obj));
    }

    // =====================================================
    // DELETE → eliminar detalle de venta
    // =====================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // =====================================================
    // PAGINACIÓN
    // =====================================================
    @GetMapping("/pageable")
    public ResponseEntity<Page<DetalleVenta>> listPage(Pageable pageable) {
        Page<DetalleVenta> page = service.listPage(pageable);
        return ResponseEntity.ok(page);
    }

    // =====================================================
    // Conversión Entity → DTO
    // =====================================================
    private DetalleVentaDTO convertToDto(DetalleVenta obj) {
        return modelMapper.map(obj, DetalleVentaDTO.class);
    }

    // =====================================================
    // Conversión DTO → Entity
    // =====================================================
    private DetalleVenta convertToEntity(DetalleVentaDTO dto) {
        return modelMapper.map(dto, DetalleVenta.class);
    }
}
