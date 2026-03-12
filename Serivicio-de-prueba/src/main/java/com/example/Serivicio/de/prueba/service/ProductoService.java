package com.example.Serivicio.de.prueba.service;

import com.example.Serivicio.de.prueba.model.Producto;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductoService {
    private List<Producto> productos = new ArrayList<>(List.of(
            new Producto(1l, "Audifonos", 500),
            new Producto(2l, "Mochila", 550),
            new Producto(3l, "Laptop", 15000)
    ));

    public List<Producto> obtenerTodos(){
        return productos;
    }

    public Producto obtenerPorId(Long id) {
        for (Producto p : productos){
            if (p.getId().equals(id)){
                return p;
            }
        }
        return null;
    }
}