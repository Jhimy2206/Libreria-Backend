package com.books.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class LibroDTO {

    private Integer idLibro;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título debe tener como máximo 100 caracteres")
    private String titulo;

    @NotBlank(message = "El ISBN es obligatorio")
    @Size(max = 20, message = "El ISBN debe tener como máximo 20 caracteres")
    private String isbn;

    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser positivo")

    private Double precio;

    @NotNull(message = "El stock es obligatorio")
    @PositiveOrZero(message = "El stock debe ser cero o positivo")
    private Integer stock;

    @NotNull(message = "El ID del autor es obligatorio")
    private Integer idAutor;

    @NotNull(message = "El ID de la categoría es obligatorio")
    private Integer idCategoria;
}