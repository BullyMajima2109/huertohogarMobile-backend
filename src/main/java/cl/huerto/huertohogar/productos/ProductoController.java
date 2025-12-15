package cl.huerto.huertohogar.productos;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService productoService; // << INYECCIÓN DEL SERVICIO

    // Modificamos el constructor para inyectar el Servicio
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public List<Producto> listar() {
        // Delega la lógica de negocio al servicio
        return productoService.listarTodos(); 
    }

    @PostMapping
    public Producto crear(@RequestBody Producto nuevo) {
        // Delega la lógica de creación al servicio
        return productoService.crearProducto(nuevo);
    }
}