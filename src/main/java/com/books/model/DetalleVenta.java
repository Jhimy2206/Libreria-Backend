package com.books.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idDetalleVenta;

    @ManyToOne
    @JoinColumn(name = "id_venta", nullable = false, foreignKey = @ForeignKey(name = "FK_DETALLE_VENTA"))
    private Venta venta;

    @ManyToOne
    @JoinColumn(name = "id_libro", nullable = false, foreignKey = @ForeignKey(name = "FK_DETALLE_LIBRO"))
    private Libro libro;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(columnDefinition = "DECIMAL(10,2)", nullable = false)
    private Double precio; // Precio del libro EN EL MOMENTO DE LA VENTA
}