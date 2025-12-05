package mx.edu.utez.catalogo_inventario.repository;

import mx.edu.utez.catalogo_inventario.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    boolean existsBySku(String sku);
}
