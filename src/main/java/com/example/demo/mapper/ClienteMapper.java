package com.example.demo.mapper;

import com.example.demo.dto.ClienteRequest;
import com.example.demo.dto.ClienteResponse;
import com.example.demo.model.Cliente;


public final class ClienteMapper {

    private ClienteMapper() {
    }

    public static ClienteResponse toResponse(Cliente cliente) {
        if (cliente == null)
            return null;

        return ClienteResponse.builder()
                .idCliente(cliente.getIdCliente())
                .nombre(cliente.getNombre())
                .direccion(cliente.getDireccion())
                .telefono(cliente.getTelefono())
                .fechaNacimiento(cliente.getFechaNacimiento())
                .condicionesMedicas(cliente.getCondicionesMedicas())
                .contactoNombre(cliente.getContactoNombre())
                .contactoTelefono(cliente.getContactoTelefono())
                .fechaRegistro(cliente.getFechaRegistro())
                .fotografia(cliente.getFotografia())
                .fotoCredencial(cliente.getFotoCredencial())
                .idGimnacio(cliente.getIdGimnacio())
                .numeroVerificado(cliente.getNumeroVerificado())
                .build();
    }

    public static Cliente toEntity(ClienteRequest dto) {
        if (dto == null)
            return null;

        return Cliente.builder()
                .nombre(dto.getNombre())
                .direccion(dto.getDireccion())
                .telefono(dto.getTelefono())
                .fechaNacimiento(dto.getFechaNacimiento())
                .condicionesMedicas(dto.getCondicionesMedicas())
                .contactoNombre(dto.getContactoNombre())
                .contactoTelefono(dto.getContactoTelefono())
                .fotografia(dto.getFotografia())
                .fotoCredencial(dto.getFotoCredencial())
                .idGimnacio(dto.getIdGimnacio())
                .build();
    }

    public static void copyToEntity(ClienteRequest dto, Cliente entity) {
        if (dto == null || entity == null)
            return;

        entity.setNombre(dto.getNombre());
        entity.setDireccion(dto.getDireccion());
        entity.setTelefono(dto.getTelefono());
        entity.setFechaNacimiento(dto.getFechaNacimiento());
        entity.setCondicionesMedicas(dto.getCondicionesMedicas());
        entity.setContactoNombre(dto.getContactoNombre());
        entity.setContactoTelefono(dto.getContactoTelefono());
        entity.setFotografia(dto.getFotografia());
        entity.setFotoCredencial(dto.getFotoCredencial());
        entity.setIdGimnacio(dto.getIdGimnacio());
    }
}
