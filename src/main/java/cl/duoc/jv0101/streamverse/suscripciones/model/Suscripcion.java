package cl.duoc.jv0101.streamverse.suscripciones.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "suscripciones")
public class Suscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Id del suscriptor es obligatorio")
    @Column
    private Long usuarioId;

    @NotBlank(message = "Plan contratado (Basico/Estandar/Premium) es obligatorio")
    @Column
    private String plan;

    @Column
    private String estado;

    @Column
    private String fechaRenovacion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() { return usuarioId; }

    public void setUsuarioId(Long usuarioId) { this.usuarioId = usuarioId; }

    public String getPlan() { return plan; }

    public void setPlan(String plan) { this.plan = plan; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }

    public String getFechaRenovacion() { return fechaRenovacion; }

    public void setFechaRenovacion(String fechaRenovacion) { this.fechaRenovacion = fechaRenovacion; }

}