package cl.huerto.huertohogar.productos;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository repo;

    public ProductoController(ProductoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Producto> listar() {
        return repo.findAll();
    }

    @PostMapping
    public Producto crear(@RequestBody Producto nuevo) {
        // En creación, el id lo genera la BD (H2)
        return repo.save(new Producto(nuevo.getNombre(), nuevo.getPrecio()));
    }
}


