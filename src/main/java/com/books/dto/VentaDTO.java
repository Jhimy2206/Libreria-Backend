package com.books.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class VentaDTO {

    private Integer idVenta;

    private LocalDateTime fecha;

    @NotNull(message = "El total es obligatorio")
    @Positive(message = "El total debe ser positivo")
    private Double total;

    @NotNull(message = "El ID del usuario es obligatorio")
    private Integer idUsuario;

    @NotEmpty(message = "Los detalles de la venta son obligatorios")
    private List<DetalleVentaDTO> detalle;
}
