package cl.huerto.huertohogar.ordenes;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long usuarioId; 
    
    private Double totalMonto;
    
    private final LocalDateTime fechaOrden;

    public Orden() {
        this.fechaOrden = LocalDateTime.now();
    }

    public Orden(Long usuarioId, Double totalMonto) {
        this.usuarioId = usuarioId;
        this.totalMonto = totalMonto;
        this.fechaOrden = LocalDateTime.now();
    }

    
    public Long getId() { return id; }
    public Long getUsuarioId() { return usuarioId; }
    public Double getTotalMonto() { return totalMonto; }
    public LocalDateTime getFechaOrden() { return fechaOrden; }

    public void setTotalMonto(Double totalMonto) { this.totalMonto = totalMonto; }
}