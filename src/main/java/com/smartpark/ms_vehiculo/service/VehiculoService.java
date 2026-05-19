package com.smartpark.ms_vehiculo.service;

import com.smartpark.ms_vehiculo.dto.VehiculoDTO;
import com.smartpark.ms_vehiculo.model.Vehiculo;
import com.smartpark.ms_vehiculo.repository.VehiculoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehiculoService {
    private static final Logger log = LoggerFactory.getLogger(VehiculoService.class);
    private final VehiculoRepository repository;

    public VehiculoService(VehiculoRepository repository) {
        this.repository = repository;
    }

    public List<Vehiculo> listarTodos() {
        log.info("Request Service: Fetching all vehicles from database");
        return repository.findAll();
    }

    public Vehiculo guardar(VehiculoDTO dto) {
        log.info("Request Service: Creating new vehicle with license plate: {}", dto.getPatente());
        if(repository.findByPatente(dto.getPatente()).isPresent()){
            log.error("Validation failed: Vehicle with plate {} already exists", dto.getPatente());
            throw new IllegalArgumentException("La patente ya se encuentra registrada");
        }
        Vehiculo vehiculo = new Vehiculo(null, dto.getPatente(), dto.getMarca(), dto.getModelo(), dto.getAnio());
        return repository.save(vehiculo);
    }
}
