package cl.huerto.huertohogar.ordenes;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    private final OrdenService ordenService; 

    public OrdenController(OrdenService ordenService) {
        this.ordenService = ordenService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Orden crearOrden(@RequestBody Orden nuevaOrden) {
        
        return ordenService.procesarYGuardarOrden(nuevaOrden);
    }

    @GetMapping("/{usuarioId}")
    public List<Orden> getOrdenesPorUsuario(@PathVariable Long usuarioId) {
        return ordenService.getHistorial(usuarioId);
    }
}