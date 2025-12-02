package com.books.config;

import com.books.dto.CategoriaDTO;
import com.books.dto.DetalleVentaDTO;
import com.books.dto.LibroDTO;
import com.books.dto.VentaDTO;
import com.books.model.Autor;
import com.books.model.Categoria;
import com.books.model.DetalleVenta;
import com.books.model.Libro;
import com.books.model.Venta;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfig {

    @Bean(name = "defaultMapper")
    public ModelMapper defaultMapper() {
        ModelMapper mapper = new ModelMapper();

        // Custom mapping for Libro to LibroDTO
        mapper.addMappings(new PropertyMap<Libro, LibroDTO>() {
            @Override
            protected void configure() {
                map(source.getAutor().getIdAutor(), destination.getIdAutor());
                map(source.getCategoria().getIdCategoria(), destination.getIdCategoria());
            }
        });

        // Custom mapping for LibroDTO to Libro
        mapper.addMappings(new PropertyMap<LibroDTO, Libro>() {
            @Override
            protected void configure() {
                skip(destination.getAutor());
                skip(destination.getCategoria());
            }
        });

        // Custom mapping for Venta to VentaDTO
        mapper.addMappings(new PropertyMap<Venta, VentaDTO>() {
            @Override
            protected void configure() {
                skip(destination.getDetalle());
            }
        });

        // Custom mapping for VentaDTO to Venta
        mapper.addMappings(new PropertyMap<VentaDTO, Venta>() {
            @Override
            protected void configure() {
                skip(destination.getDetalle());
            }
        });

        // Custom mapping for DetalleVentaDTO to DetalleVenta
        mapper.addMappings(new PropertyMap<DetalleVentaDTO, DetalleVenta>() {
            @Override
            protected void configure() {
                skip(destination.getVenta());
                skip(destination.getIdDetalleVenta());
            }
        });

        // Custom mapping for DetalleVenta to DetalleVentaDTO
        mapper.addMappings(new PropertyMap<DetalleVenta, DetalleVentaDTO>() {
            @Override
            protected void configure() {
                skip(destination.getIdVenta());
            }
        });

        return mapper;
    }

}
