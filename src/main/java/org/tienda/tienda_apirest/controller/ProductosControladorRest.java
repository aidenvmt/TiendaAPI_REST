package org.tienda.tienda_apirest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.tienda.tienda_apirest.domain.Productos;
import org.tienda.tienda_apirest.service.ProductosService;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductosControladorRest {

    @Autowired
    ProductosService productosService;

    @GetMapping("/productos")
    public List mostrarProductos(){

        return productosService.mostrarTodosProductos();

    }
    @GetMapping("/productos/{id}")
    public Optional<Productos> mostrarProductoPorId(@PathVariable Long id){
        return productosService.mostrarPorId(id);
    }

    @GetMapping("/productos/nombre/{nombre}")
    public List<Productos> mostrarProductoPorNombre(@PathVariable String nombre){
        return productosService.mostrarPorNombre(nombre);
    }

    @PostMapping("/productos/añadir")
    public Productos añadirProducto(@RequestBody Productos producto){
        return productosService.añadir_producto(producto);
    }





}
