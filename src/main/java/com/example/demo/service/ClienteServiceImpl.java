package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.repository.ClienteRepository;

import com.example.demo.mapper.ClienteMapper;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import com.example.demo.dto.ClienteResponse;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements ClienteService{
    private final ClienteRepository repository;

    @Override
    public List<ClienteResponse> findAll() {
        return repository.findAll().stream()
                .map(ClienteMapper::toResponse)
                .toList();
    }

    

}
