package com.eurekabank.service;

import com.eurekabank.dto.AgenciaDTO;
import com.eurekabank.model.Agencia;
import com.eurekabank.repository.AgenciaRepository;
import java.util.List;

/**
 * Servicio que aplica validaciones geograficas antes de exponer agencias al mapa.
 */
public class AgenciaService {

    private final AgenciaRepository repository;

    public AgenciaService() {
        this(new AgenciaRepository());
    }

    public AgenciaService(AgenciaRepository repository) {
        this.repository = repository;
    }

    public List<AgenciaDTO> obtenerAgenciasDisponibles() {
        List<Agencia> agencias = repository.listarAgenciasActivas();
        return agencias.stream()
            .filter(a -> a.getLatitud() != null && a.getLongitud() != null)
            .filter(a -> a.getLatitud().doubleValue() >= -90.0 && a.getLatitud().doubleValue() <= 90.0)
            .filter(a -> a.getLongitud().doubleValue() >= -180.0 && a.getLongitud().doubleValue() <= 180.0)
            .map(AgenciaDTO::fromEntity)
            .toList();
    }
}
