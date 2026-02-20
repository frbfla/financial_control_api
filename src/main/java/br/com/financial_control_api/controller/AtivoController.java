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

import br.com.financial_control_api.dto.AtivoDTO;
import br.com.financial_control_api.service.AtivoService;
import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/api/ativos")
public class AtivoController {

    private final AtivoService service;

    public AtivoController(AtivoService service) {
        this.service = service;
    }

    @GetMapping
    public List<AtivoDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public AtivoDTO buscarPorId(@PathVariable Long id) {
        try {
            return service.buscarPorId(id);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
    
    @GetMapping("/buscarCarteira/{idUsuario}")
    public List<AtivoDTO> buscarCarteira(@PathVariable String idUsuario) {
        return service.buscarCarteira(idUsuario);
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<AtivoDTO> criar(@RequestBody AtivoDTO ativoDTO) {
    	try {
    		AtivoDTO salvo = service.criar(ativoDTO);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);	
		} catch (Exception e) {
			throw new ResponseStatusException(HttpStatus.NOT_ACCEPTABLE, e.getMessage());
		}
        
    }

    @PutMapping("/{id}")
    public AtivoDTO atualizar(@PathVariable Long id, @RequestBody AtivoDTO ativoDTO) {
        try {
            return service.atualizar(id, ativoDTO);
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        try {
            service.remover(id);
            return ResponseEntity.noContent().build();
        } catch (EntityNotFoundException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}