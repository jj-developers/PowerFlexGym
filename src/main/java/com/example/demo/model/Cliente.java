package com.example.demo.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name="cliente")
public class Cliente {
   @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_cliente", nullable = false)
    private Integer idCliente;

    @Column(name = "nombre", nullable = false, length = 255)
    private String nombre;

    @Column(name = "direccion", nullable = false, length = 150)
    private String direccion;

    @Column(name = "telefono", unique = true, length = 10)
    private String telefono;

    @Column(name = "fecha_nacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    @Column(name = "condiciones_medicas", nullable = false)
    private Boolean condicionesMedicas;

    @Column(name = "contacto_nombre", nullable = false, length = 255)
    private String contactoNombre;

    @Column(name = "contacto_telefono", nullable = false, length = 10)
    private String contactoTelefono;

    @Column(name = "fecha_registro", nullable = false, updatable = false,
            columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime fechaRegistro;

    @Column(name = "fotografia", nullable = false, length = 255,
            columnDefinition = "VARCHAR(255) DEFAULT 'assets/images/avatars/01.png'")
    private String fotografia;

    @Column(name = "foto_credencial", nullable = false, length = 255)
    private String fotoCredencial;

    @Column(name = "id_gimnacio", nullable = false)
    private Integer idGimnacio;

    @Column(name = "numero_verificado", nullable = false,
            columnDefinition = "BOOLEAN DEFAULT FALSE")
    private Boolean numeroVerificado;


    
}
