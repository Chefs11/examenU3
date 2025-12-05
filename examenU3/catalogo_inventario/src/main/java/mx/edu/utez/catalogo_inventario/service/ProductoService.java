package mx.edu.utez.catalogo_inventario.service;


import mx.edu.utez.catalogo_inventario.dtos.ProductoDto;
import mx.edu.utez.catalogo_inventario.model.Producto;
import mx.edu.utez.catalogo_inventario.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    //CREAR PRODUCTO
    public Map<String, Object> crearProducto (ProductoDto dto){
        Map<String, Object> respuesta = new HashMap<>();

        if (productoRepository.existsBySku(dto.getSku())) {
            respuesta.put("mensaje", "Ya existe un producto con ese sku");
            respuesta.put("code", 400);
            return respuesta;
        }

            Producto productoNuevo = new Producto();
            productoNuevo.setSku(dto.getSku());
            productoNuevo.setNombre(dto.getNombre());
            productoNuevo.setPrecio(dto.getPrecio());
            productoNuevo.setId(dto.getId());
            productoNuevo.setStock(dto.getStock());

            Producto productoGuardado = productoRepository.save(productoNuevo);
            respuesta.put("mensaje", "Producto creado con exito");
            respuesta.put("producto", productoGuardado);
            respuesta.put("code", 200);
            return respuesta;

    }

    //OBTENER PRODUCTO
    public List<Producto> obtenerTodosProductos (){
        return productoRepository.findAll();
    }

    //OBTENER PRODUCTO POR ID
    public Map<String, Object>obtenerProductoPorId(Integer id){
        Map<String, Object> respuesta = new HashMap<>();

        Optional<Producto> optionalProducto = productoRepository.findById(id);
        if(optionalProducto.isPresent()){
            respuesta.put("producto", optionalProducto.get());
            respuesta.put("mensaje", "Producto encontrado");
            respuesta.put("code", 200);
            return respuesta;
        }else {
            respuesta.put("mensaje", "Producto no encontrado");
            respuesta.put("code", 400);
        }

        return respuesta;
    }

    //ACTUALIZAR PRODUCTO
   // public Map<String, Object> actualizarProducto (
       //     Integer id,
          //  ProductoDto productoDto
 //   ){

      //  Map<String, Object> mapResponce = new HashMap<>();
      //  Optional<Producto> optionalProducto = productoRepository.findById(id);

     //   if (optionalProducto.isPresent()) {
            //se actualiza
        //    Producto productoExistente = optionalProducto.get();

        //    productoExistente.setNombre(ProductoDto.getNombre());
         //   productoExistente.setPrecio(ProductoDto.getPrecio());
         //   productoRepository.save(productoExistente);
         //   mapResponce.put("producto", productoExistente);
           // mapResponce.put("code", 200);
     //   }else{
            // responde que no existe
        //    mapResponce.put("mensaje", "Persona no encontrada");
         //   mapResponce.put("code", 404);
      //  }
      //  return mapResponce;
   // }
}
