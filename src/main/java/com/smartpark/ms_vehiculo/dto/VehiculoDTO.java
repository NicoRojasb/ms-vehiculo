package com.smartpark.ms_vehiculo.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class VehiculoDTO {
    @NotBlank(message = "La patente es obligatoria")
    @Pattern(regexp = "^[A-Z]{2,4}[0-9]{2,4}$", message = "Formato de patente inválido")
    private String patente;

    @NotBlank(message = "La marca es obligatoria")
    private String marca;

    @NotBlank(message = "El modelo es obligatorio")
    private String modelo;

    @Min(value = 1900, message = "Año no permitido")
    @Max(value = 2027, message = "Año no puede ser superior al actual")
    private Integer anio;
}
