package cl.huerto.huertohogar.ordenes;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class OrdenService {

    private final OrdenRepository ordenRepository;

    public OrdenService(OrdenRepository ordenRepository) {
        this.ordenRepository = ordenRepository;
    }

    public Orden procesarYGuardarOrden(Orden nuevaOrden) {
    
        return ordenRepository.save(nuevaOrden);
    }

    public List<Orden> getHistorial(Long usuarioId) {
        return ordenRepository.findByUsuarioId(usuarioId);
    }
}