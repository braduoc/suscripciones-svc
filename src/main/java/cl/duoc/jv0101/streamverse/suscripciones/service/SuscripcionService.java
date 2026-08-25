package cl.duoc.jv0101.streamverse.suscripciones.service;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import cl.duoc.jv0101.streamverse.suscripciones.model.Suscripcion;
import cl.duoc.jv0101.streamverse.suscripciones.repository.SuscripcionRepository;

@Service
public class SuscripcionService {

    private final SuscripcionRepository repository;

    public SuscripcionService(SuscripcionRepository repository) {
        this.repository = repository;
    }

    public List<Suscripcion> findAll() {
        return repository.findAll();
    }

    public Optional<Suscripcion> findById(Long id) {
        return repository.findById(id);
    }

    public Suscripcion create(Suscripcion recurso) {
        return repository.save(recurso);
    }

    public Optional<Suscripcion> update(Long id, Suscripcion datos) {
        return repository.findById(id).map(existente -> {
            existente.setUsuarioId(datos.getUsuarioId());
            existente.setPlan(datos.getPlan());
            existente.setEstado(datos.getEstado());
            existente.setFechaRenovacion(datos.getFechaRenovacion());
            return repository.save(existente);
        });
    }

    public boolean delete(Long id) {
        return repository.findById(id).map(existente -> {
            repository.delete(existente);
            return true;
        }).orElse(false);
    }
}
