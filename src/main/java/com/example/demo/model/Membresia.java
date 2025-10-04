package com.example.demo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "membresias")
public class Membresia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_membresia", nullable = false)
    private Integer idMembresia;

    @Column(name = "membresia", nullable = false, length = 50)
    private String membresia;

    @Column(name = "duracion", nullable = false, length = 4)
    private String duracion;

    @Column(name = "precio", nullable = false)
    private Double precio;

    @Column(name = "estado", nullable = false)
    private Integer estado;

    @Column(name = "id_gimnasio", nullable = false, insertable = false, updatable = false)
    private Integer idGimnasio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_gimnasio", nullable = false)
    private Gimnasio gimnasio;

    @OneToMany(mappedBy = "membresia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MembresiaCliente> membresiasClientes;

    @OneToMany(mappedBy = "membresia", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<VentaMembresia> ventasMembresias;
}
