package com.example.demo.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Value
@Builder
public class ClienteResponse {

    private Integer idCliente;

    private String nombre;

    private String direccion;

    private String telefono;

    private LocalDate fechaNacimiento;

    private Boolean condicionesMedicas;

    private String contactoNombre;

    private String contactoTelefono;

    private LocalDateTime fechaRegistro;

    private String fotografia;

    private String fotoCredencial;

    private Integer idGimnacio;

    private Boolean numeroVerificado;
}