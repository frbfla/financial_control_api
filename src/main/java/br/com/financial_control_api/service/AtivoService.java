package br.com.financial_control_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import br.com.financial_control_api.business.AtivoBusiness;
import br.com.financial_control_api.dto.AtivoDTO;
import br.com.financial_control_api.model.Ativo;
import br.com.financial_control_api.repository.AtivoRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class AtivoService {

    private final AtivoRepository repository;
    private final AtivoBusiness ativoBusiness;

    public AtivoService(AtivoRepository repository, AtivoBusiness ativoBusiness) {
        this.repository = repository;
        this.ativoBusiness = ativoBusiness;
    }

    public List<AtivoDTO> listar() {
        return repository.findAll().stream()
                .map(AtivoDTO::new)
                .collect(Collectors.toList());
    }

    public AtivoDTO buscarPorId(Long id) {
        Ativo ativo = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Ativo não encontrado"));
        return new AtivoDTO(ativo);
    }
    
	public List<AtivoDTO> buscarCarteira(String idUsuario) {
		return repository.buscarCarteira(Long.valueOf(idUsuario)).stream()
                .map(AtivoDTO::new)
                .collect(Collectors.toList());
	}

    public AtivoDTO criar(AtivoDTO dto) {    

        ativoBusiness.validarCriacaoAtivo(dto, dto.getUsuario().getId());

        Ativo ativo = dto.toEntity();
        ativo.setUsuario(dto.getUsuario()); 
        ativo = repository.save(ativo);
        return new AtivoDTO(ativo);
    }

    public AtivoDTO atualizar(Long id, AtivoDTO dto) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Ativo não encontrado");
        }
        
        // Na atualização, o código pode mudar? Se sim, validar também.
        // Vou buscar o ativo existente para garantir que pertence ao usuário.
        Ativo ativoExistente = repository.findById(id).orElseThrow();
        
        if (!ativoExistente.getCodigo().equals(dto.getCodigo())) {
             ativoBusiness.validarCriacaoAtivo(dto, ativoExistente.getUsuario().getId());
        }

        Ativo ativo = dto.toEntity();
        ativo.setId(id);
        ativo.setUsuario(ativoExistente.getUsuario()); // Manter usuário original
        ativo = repository.save(ativo);
        return new AtivoDTO(ativo);
    }

    public void remover(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Ativo não encontrado");
        }
        repository.deleteById(id);
    }

}