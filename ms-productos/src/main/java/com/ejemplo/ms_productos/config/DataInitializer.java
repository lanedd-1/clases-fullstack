package com.ejemplo.ms_productos.config;


import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ejemplo.ms_productos.model.Producto;
import com.ejemplo.ms_productos.repository.ProductoRepository;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner{
    private static final Logger logger= LoggerFactory.getLogger(DataInitializer.class);

    private final ProductoRepository prodRepo;

    @Override
    public void run(String... args){
        //verificamos si no hay registros
        if(prodRepo.count()>0){
            logger.info("BD ya contiene productos. Se omite carga inicial");
            return;
        }
        else{
            logger.info("Cargando datos de prueba ...");
            prodRepo.save(new Producto(null,"Notebook Alien","SFDG1",new BigDecimal("45999.99"), 23, "Notebook de otro mundo","Computacion"));
            logger.info("{} productos cargados correctamente",prodRepo.count());
        }
    }
}
