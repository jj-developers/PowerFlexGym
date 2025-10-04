package com.example.demo.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ClienteRequest;
import com.example.demo.dto.ClienteResponse;
import com.example.demo.service.ClienteService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/Clientes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", methods= {RequestMethod.GET, RequestMethod.POST, RequestMethod.DELETE, RequestMethod.PUT})
public class ClienteController {

    private final ClienteService service;

    @GetMapping
    public List<ClienteResponse> findAll() {
        return service.findAll();
    }

}

