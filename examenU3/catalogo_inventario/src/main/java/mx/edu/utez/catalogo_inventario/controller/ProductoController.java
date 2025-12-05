package mx.edu.utez.catalogo_inventario.controller;


import mx.edu.utez.catalogo_inventario.dtos.ProductoDto;
import mx.edu.utez.catalogo_inventario.model.Producto;
import mx.edu.utez.catalogo_inventario.service.ProductoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/producto")
@CrossOrigin("*")
public class ProductoController {

    private final ProductoService productoService;
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @PostMapping("")
    public ResponseEntity<Object> create (@RequestBody ProductoDto productoDto) {
        Map<String, Object> mapResponse = productoService.crearProducto(productoDto);
        return new ResponseEntity<>(mapResponse, HttpStatus.CREATED);
    }

    @GetMapping("")
    public ResponseEntity<Object> getAll() {
        List<Producto> productos = productoService.obtenerTodosProductos();
        return ResponseEntity.ok(productos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getById(@PathVariable Integer id) {
        Map<String, Object> respuesta = productoService.obtenerProductoPorId(id);

        int status = (int) respuesta.getOrDefault("code", 200);

        return ResponseEntity
                .status(status)
                .body(respuesta);
    }
}
