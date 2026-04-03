package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaResponseDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper.PessoaDTOMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pessoas")
public class PessoaControllerAdapter {

    private final PessoaServicePort pessoaServicePort;

    public PessoaControllerAdapter(PessoaServicePort pessoaServicePort) {
        this.pessoaServicePort = pessoaServicePort;
    }

    @PostMapping
    public ResponseEntity<PessoaResponseDTO> cadastrar(@RequestBody PessoaDTO requestDTO) {

        PessoaBO pessoaBO = PessoaDTOMapper.toBo(requestDTO);

        PessoaBO pessoaSalva = pessoaServicePort.salvar(pessoaBO);

        PessoaResponseDTO responseDTO = PessoaDTOMapper.toResponseDto(pessoaSalva);

        return ResponseEntity.status(201).body(responseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaResponseDTO> buscarPorId(@PathVariable UUID id) {
        PessoaBO pessoaBO = pessoaServicePort.buscarPorId(id);
        return ResponseEntity.ok(PessoaDTOMapper.toResponseDto(pessoaBO));
    }

    @GetMapping
    public ResponseEntity<List<PessoaResponseDTO>> listarTodos() {
        List<PessoaResponseDTO> pessoas = pessoaServicePort.listarTodos()
                .stream()
                .map(PessoaDTOMapper::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(pessoas);
    }
}