package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class ClienteRequest {

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 255, message = "El nombre no debe exceder los 255 caracteres")
    private String nombre;

    @NotBlank(message = "La dirección no puede estar vacía")
    @Size(max = 150, message = "La dirección no debe exceder los 150 caracteres")
    private String direccion;

    @Pattern(regexp = "\\d{10}", message = "El teléfono debe tener exactamente 10 dígitos")
    private String telefono;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    private LocalDate fechaNacimiento;

    @NotNull(message = "Debe indicar si tiene condiciones médicas")
    private Boolean condicionesMedicas;

    @NotBlank(message = "El nombre del contacto no puede estar vacío")
    @Size(max = 255, message = "El nombre del contacto no debe exceder los 255 caracteres")
    private String contactoNombre;

    @NotBlank(message = "El teléfono del contacto no puede estar vacío")
    @Pattern(regexp = "\\d{10}", message = "El teléfono del contacto debe tener exactamente 10 dígitos")
    private String contactoTelefono;


    @Size(max = 255, message = "La fotografía no debe exceder los 255 caracteres")
    private String fotografia;

    @NotBlank(message = "La foto de la credencial es obligatoria")
    @Size(max = 255, message = "La foto de la credencial no debe exceder los 255 caracteres")
    private String fotoCredencial;

    @NotNull(message = "El ID del gimnasio es obligatorio")
    private Integer idGimnacio;

}

