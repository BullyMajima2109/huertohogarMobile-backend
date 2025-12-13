package cl.huerto.huertohogar.productos;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;


    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
       
        return productoRepository.findAll();
    }

    public Producto crearProducto(Producto nuevoProducto) {
      
        return productoRepository.save(new Producto(nuevoProducto.getNombre(), nuevoProducto.getPrecio()));
    }
}