package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario", nullable = false)
    private Integer idUsuario;

    @Column(name = "usuario", nullable = false, length = 50)
    private String usuario;

    @Column(name = "correo", nullable = false, length = 255)
    private String correo;

    @Column(name = "telefono", nullable = false, length = 10)
    private String telefono;

    @Column(name = "nombre", nullable = false, length = 150)
    private String nombre;

    @Column(name = "id_rol", nullable = false, insertable = false, updatable = false)
    private Integer idRol;

    @Column(name = "contrasena", nullable = false, length = 255)
    private String contrasena;

    @Column(name = "estado", nullable = false)
    private Integer estado;

    @Column(name = "id_gimnasio", nullable = false, insertable = false, updatable = false)
    private Integer idGimnasio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_rol", nullable = false)
    private Rol rol;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_gimnasio", nullable = false)
    private Gimnasio gimnasio;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ticket> tickets;

    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VentaMembresia> ventasMembresias;
}
