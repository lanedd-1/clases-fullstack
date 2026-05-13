package com.ejemplo.ms_productos.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoResponseDTO {
    private Long id;
    private String nombre;
    private String sku;
    private String descripcion;
    private String categoria;
    private Integer stock;
    //campo calculado: no existe en la BD, se genera al mapear
    private boolean disponible;
}
