package com.powerfuel.powerfuelapi.controller;

import com.powerfuel.powerfuelapi.dao.ProductoDAO;
import com.powerfuel.powerfuelapi.model.Producto;
import com.powerfuel.powerfuelapi.repository.ProductoRepository;
import com.powerfuel.powerfuelapi.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @Autowired
    private ProductoRepository productoRepository;

    // Endpoint con FILTRO
    @GetMapping("/caros")
    public List<Producto> getProductosCaros(@RequestParam BigDecimal precio) {
        return productoService.obtenerProductosCaros(precio);
    }

    // Endpoint con DAO
    @GetMapping("/listar")
    public List<ProductoDAO> listarProductosDAO() {
        return productoService.listarTodosDAO();
    }

    // Endpoint para listar todos
    @GetMapping
    public List<Producto> listarTodos() {
        return productoService.listarTodos();
    }

    // Endpoint POST
    @PostMapping
    public Producto crear(@RequestBody Producto producto) {
        return productoRepository.save(producto);
    }

    // Endpoint PUT
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @RequestBody Producto datos) {
        return productoRepository.findById(id)
                .map(producto -> {
                    producto.setNombre(datos.getNombre());
                    producto.setDescripcion(datos.getDescripcion());
                    producto.setPrecio(datos.getPrecio());
                    producto.setStock(datos.getStock());
                    producto.setCategoria(datos.getCategoria());
                    producto.setMarca(datos.getMarca());
                    producto.setImagen(datos.getImagen());
                    return ResponseEntity.ok(productoRepository.save(producto));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Endpoint para identificar qué instancia responde (Práctica 2)
    @GetMapping("/instance")
    public Map<String, String> instance() {
        String instance = System.getenv().getOrDefault("APP_INSTANCE", "INSTANCIA_1");
        return Map.of(
            "instance", instance,
            "message", "Solicitud atendida correctamente"
        );
    }
}