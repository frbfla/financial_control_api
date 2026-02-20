package br.com.financial_control_api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.financial_control_api.dto.OperacaoDTO;
import br.com.financial_control_api.service.OperacaoService;
import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/api/operacao")
public class OperacaoController {

    private final OperacaoService service;

    public OperacaoController(OperacaoService service) {
        this.service = service;
    }

    @GetMapping("/listar")
    public List<OperacaoDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public OperacaoDTO buscarPorId(@PathVariable Long id) {
        try {
            return service.buscarPorId(id);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<OperacaoDTO> criar(@RequestBody OperacaoDTO operacaoDTO) {
        try {
            OperacaoDTO salvo = service.criar(operacaoDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PutMapping("/atualizar/{id}")
    public OperacaoDTO atualizar(@PathVariable Long id, @RequestBody OperacaoDTO operacaoDTO) {
        try {
            return service.atualizar(id, operacaoDTO);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @DeleteMapping("/remover/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        try {
            service.remover(id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}