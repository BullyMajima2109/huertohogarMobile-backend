package cl.huerto.huertohogar;

import cl.huerto.huertohogar.productos.Producto;
import cl.huerto.huertohogar.productos.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeed implements CommandLineRunner {

    private final ProductoRepository repo;

    public DataSeed(ProductoRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        repo.save(new Producto("Tomate", 990));
        repo.save(new Producto("Lechuga", 790));
        repo.save(new Producto("Palta", 1990));
    }
}
