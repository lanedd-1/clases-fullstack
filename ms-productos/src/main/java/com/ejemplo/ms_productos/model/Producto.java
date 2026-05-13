package com.ejemplo.ms_productos.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "productos")
@Entity
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false,length = 100)
    private String nombre;
    @Column(nullable = false,unique = true,length = 20)
    private String sku;
    @Column(nullable = false)
    private BigDecimal precio;
    @Column(nullable = false)
    private Integer stock;
    @Column(length = 300)
    private String descripcion;
    @Column(length = 300)
    private String categoria;
}
