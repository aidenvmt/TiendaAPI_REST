package org.tienda.tienda_apirest.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.tienda.tienda_apirest.domain.Productos;
import org.tienda.tienda_apirest.repository.IProductos;

import java.util.*;


@Service
public class ProductosService {

    @Autowired
    IProductos productos_repository;

    /*
    List<Productos> productos_lista= new ArrayList<>(Arrays.asList(
            new Productos(null, "Teclado Mecánico RGB", "Teclado gaming con luces RGB y switches mecánicos", 79.99f, "Tecnología", new Date()),
            new Productos(null, "Ratón Inalámbrico", "Ratón ergonómico inalámbrico con batería recargable", 24.50f, "Tecnología", new Date()),
            new Productos(null, "Monitor 24 Pulgadas", "Monitor Full HD de 24 pulgadas para oficina o gaming", 189.99f, "Tecnología", new Date()),
            new Productos(null, "Auriculares Gaming", "Auriculares con micrófono y sonido envolvente", 59.95f, "Tecnología", new Date()),
            new Productos(null, "Webcam HD", "Cámara web 1080p ideal para videollamadas", 39.90f, "Tecnología", new Date()),
            new Productos(null, "Silla Gamer", "Silla ergonómica ajustable para gaming", 249.99f, "Hogar", new Date()),
            new Productos(null, "Disco SSD 1TB", "Unidad SSD de alta velocidad 1TB", 99.99f, "Tecnología", new Date()),
            new Productos(null, "Altavoces Bluetooth", "Altavoces portátiles con conexión Bluetooth", 45.00f, "Tecnología", new Date()),
            new Productos(null, "Micrófono USB", "Micrófono para streaming y grabación", 69.99f, "Tecnología", new Date()),
            new Productos(null, "Laptop 15\"", "Portátil 15 pulgadas con buen rendimiento", 899.99f, "Tecnología", new Date()),
            new Productos(null, "Tablet Android", "Tablet Android pantalla HD 10 pulgadas", 299.99f, "Tecnología", new Date()),
            new Productos(null, "Smartphone 128GB", "Teléfono móvil con 128GB de almacenamiento", 699.99f, "Tecnología", new Date()),
            new Productos(null, "Cargador USB-C", "Cargador rápido USB tipo C", 19.99f, "Tecnología", new Date()),
            new Productos(null, "Cable HDMI", "Cable HDMI de alta velocidad", 12.50f, "Tecnología", new Date()),
            new Productos(null, "Memoria USB 64GB", "Pendrive de 64GB USB 3.0", 14.99f, "Tecnología", new Date()),
            new Productos(null, "Router WiFi 6", "Router de alta velocidad WiFi 6", 129.99f, "Tecnología", new Date()),
            new Productos(null, "Impresora Multifunción", "Impresora, escáner y copiadora", 159.99f, "Oficina", new Date()),
            new Productos(null, "Ventilador Portátil", "Ventilador pequeño recargable", 34.99f, "Hogar", new Date()),
            new Productos(null, "Lámpara LED", "Lámpara de escritorio LED regulable", 22.90f, "Hogar", new Date()),
            new Productos(null, "Mochila para Laptop", "Mochila resistente para portátil", 49.99f, "Accesorios", new Date()),
            new Productos(null, "Smartwatch", "Reloj inteligente con monitor de salud y notificaciones", 199.99f, "Tecnología", new Date()),
            new Productos(null, "Cámara Digital", "Cámara compacta de alta resolución para fotografía", 549.99f, "Tecnología", new Date()),
            new Productos(null, "Power Bank 20000mAh", "Batería externa de gran capacidad", 39.99f, "Tecnología", new Date()),
            new Productos(null, "Soporte para Monitor", "Base ajustable para elevar el monitor", 27.99f, "Oficina", new Date()),
            new Productos(null, "Mouse Pad XL", "Alfombrilla grande para ratón gaming", 18.50f, "Tecnología", new Date()),
            new Productos(null, "Procesador Ryzen 7", "CPU de alto rendimiento para gaming y edición", 329.99f, "Tecnología", new Date()),
            new Productos(null, "Tarjeta Gráfica RTX", "GPU para gaming de última generación", 799.99f, "Tecnología", new Date()),
            new Productos(null, "Memoria RAM 16GB", "Módulo de RAM DDR4 de 16GB", 74.99f, "Tecnología", new Date()),
            new Productos(null, "Fuente 750W", "Fuente de alimentación para PC gaming", 89.99f, "Tecnología", new Date()),
            new Productos(null, "Placa Base ATX", "Placa madre compatible con procesadores modernos", 159.99f, "Tecnología", new Date()),
            new Productos(null, "Ventilador RGB", "Ventilador con iluminación RGB para PC", 15.99f, "Tecnología", new Date()),
            new Productos(null, "Caja PC Gaming", "Torre con diseño gaming y buena ventilación", 109.99f, "Tecnología", new Date()),
            new Productos(null, "Disco HDD 2TB", "Disco duro mecánico de gran capacidad", 69.99f, "Tecnología", new Date()),
            new Productos(null, "Adaptador Bluetooth", "Adaptador USB para conexión Bluetooth", 11.99f, "Tecnología", new Date()),
            new Productos(null, "Hub USB", "Multiplicador de puertos USB", 25.99f, "Tecnología", new Date()),
            new Productos(null, "Cámara Web Full HD", "Webcam 1080p para streaming", 49.99f, "Tecnología", new Date()),
            new Productos(null, "Trípode para Cámara", "Trípode ajustable para fotografía", 35.00f, "Accesorios", new Date()),
            new Productos(null, "Anillo de Luz LED", "Luz para streaming y videollamadas", 29.99f, "Tecnología", new Date()),
            new Productos(null, "Mando para PC", "Controlador compatible con PC", 44.99f, "Tecnología", new Date()),
            new Productos(null, "Consola Retro", "Consola con juegos clásicos integrados", 89.99f, "Tecnología", new Date())
    ));

    @PostConstruct
    public void cargarDatos(){
        productos_repository.saveAll(productos_lista);
    }

     */



    public Productos añadir_producto(Productos producto) {

        return productos_repository.save(producto);


    }

    public void eliminar_productoPorId(Long id) {

        productos_repository.deleteById(id);

    }

    public List mostrarTodosProductos() {

        return productos_repository.findAll();


    }

    public Optional<Productos> mostrarPorId(Long id) {
        return productos_repository.findById(id);
    }
    public List<Productos> mostrarPorNombre(String nombre){
        return productos_repository.findByNombreContainingIgnoreCase(nombre);
    }

}


