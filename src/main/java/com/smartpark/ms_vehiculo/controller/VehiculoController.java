package com.smartpark.ms_vehiculo.controller;

import com.smartpark.ms_vehiculo.dto.VehiculoDTO;
import com.smartpark.ms_vehiculo.model.Vehiculo;
import com.smartpark.ms_vehiculo.service.VehiculoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
public class VehiculoController {
    private final VehiculoService service;

    public VehiculoController(VehiculoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Vehiculo>> getAllVehicles() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @PostMapping
    public ResponseEntity<Vehiculo> createVehicle(@Valid @RequestBody VehiculoDTO dto) {
        return new ResponseEntity<>(service.guardar(dto), HttpStatus.CREATED);
    }
}
