package com.ejemplo.ms_productos.dto;

import java.math.BigDecimal;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductoRequestDTO {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(min=2,max=100,message = "el nombre debe contener entre 2 y 100 caracteres")
    private String nombre;
    @NotBlank(message = "El sku es obligatorio")
    private String sku;
    @NotNull(message = "el precio es obligatorio")
    private BigDecimal precio;
    @NotNull(message="el stock es pbligatorio")
    @Positive
    private Integer stock;
    @Size(max=300,message = "La descripcion no puede superar los 300 caracteres")
    private String descripcion;
    @Size(max=300,message = "La categoria no puede superar los 300 caracteres")
    private String categoria;
}
