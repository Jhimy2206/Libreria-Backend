package com.books.controller;

import com.books.dto.DetalleVentaDTO;
import com.books.dto.VentaDTO;
import com.books.model.DetalleVenta;
import com.books.model.Venta;
import com.books.service.IVentaService;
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
import java.util.stream.Collectors;

@RestController
@RequestMapping("/ventas")
@RequiredArgsConstructor
public class VentaController {

    private final IVentaService service;
    private final IUsuarioService usuarioService;

    @Qualifier("defaultMapper")
    private final ModelMapper modelMapper;

    // =====================================================
    // GET → obtener todas las ventas
    // =====================================================
    @GetMapping
    public ResponseEntity<List<VentaDTO>> findAll() throws Exception {
        List<VentaDTO> list = service.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(list);
    }

    // =====================================================
    // GET → obtener venta por ID
    // =====================================================
    @GetMapping("/{id}")
    public ResponseEntity<VentaDTO> findById(@PathVariable("id") Integer id) throws Exception {
        VentaDTO dto = convertToDto(service.findById(id));
        return ResponseEntity.ok(dto);
    }

    // =====================================================
    // POST → registrar una venta
    // =====================================================
    @PostMapping
    public ResponseEntity<VentaDTO> save(@Valid @RequestBody VentaDTO dto) throws Exception {
        Venta obj = convertToEntity(dto);
        obj = service.save(obj);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(obj.getIdVenta())
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // =====================================================
    // PUT → actualizar una venta
    // =====================================================
    @PutMapping("/{id}")
    public ResponseEntity<VentaDTO> update(
            @Valid @PathVariable("id") Integer id,
            @RequestBody VentaDTO dto) throws Exception {

        Venta obj = service.update(convertToEntity(dto), id);
        return ResponseEntity.ok(convertToDto(obj));
    }

    // =====================================================
    // DELETE → eliminar una venta
    // =====================================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Integer id) throws Exception {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // =====================================================
    // PAGINACIÓN → obtener ventas por página
    // =====================================================
    @GetMapping("/pageable")
    public ResponseEntity<Page<Venta>> listPage(Pageable pageable) {
        Page<Venta> page = service.listPage(pageable);
        return ResponseEntity.ok(page);
    }

    // =====================================================
    // CONVERTERS DTO ↔ ENTITY
    // =====================================================
    private VentaDTO convertToDto(Venta obj) {
        VentaDTO dto = modelMapper.map(obj, VentaDTO.class);
        // Manually set idUsuario from the Usuario entity
        if (obj.getUsuario() != null) {
            dto.setIdUsuario(obj.getUsuario().getIdUsuario());
        }
        // Manually map detalle to avoid ModelMapper issues with PersistentBag
        if (obj.getDetalle() != null) {
            dto.setDetalle(obj.getDetalle().stream()
                    .map(detalle -> {
                        DetalleVentaDTO detalleDto = modelMapper.map(detalle, DetalleVentaDTO.class);
                        if (detalle.getVenta() != null) {
                            detalleDto.setIdVenta(detalle.getVenta().getIdVenta());
                        }
                        if (detalle.getLibro() != null) {
                            detalleDto.setIdLibro(detalle.getLibro().getIdLibro());
                        }
                        return detalleDto;
                    })
                    .collect(Collectors.toList()));
        }
        return dto;
    }

    private Venta convertToEntity(VentaDTO dto) throws Exception {
        Venta venta = modelMapper.map(dto, Venta.class);

        // Set usuario manually from idUsuario
        if (dto.getIdUsuario() != null) {
            com.books.model.Usuario usuario = usuarioService.findById(dto.getIdUsuario());
            venta.setUsuario(usuario);
        }

        // Map detalle manually
        if (dto.getDetalle() != null) {
            venta.setDetalle(dto.getDetalle().stream()
                    .map(detalleDto -> {
                        DetalleVenta detalle = modelMapper.map(detalleDto, DetalleVenta.class);
                        detalle.setVenta(venta); // Set the relationship
                        return detalle;
                    })
                    .collect(Collectors.toList()));
        }

        return venta;
    }
}
