package com.books.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Integer idVenta;

    @Column(nullable = false)
    private LocalDateTime fecha;

    @Column(columnDefinition = "DECIMAL(10,2)", nullable = false)
    private Double total;

    // Quién compró
    @ManyToOne
    @JoinColumn(name = "id_usuario", nullable  = false, foreignKey = @ForeignKey(name = "FK_VENTA_USUARIO"))
    private Usuario usuario;

    // Lista de libros en esta venta
    // 'cascade = ALL' permite que al guardar la Venta, se guarden los detalles automáticamente
    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<DetalleVenta> detalle;
}