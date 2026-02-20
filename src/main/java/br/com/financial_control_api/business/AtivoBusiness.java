package br.com.financial_control_api.business;

import org.springframework.stereotype.Service;

import br.com.financial_control_api.dto.AtivoDTO;
import br.com.financial_control_api.repository.AtivoRepository;

@Service
public class AtivoBusiness {

    private final AtivoRepository repository;

    public AtivoBusiness(AtivoRepository repository) {
        this.repository = repository;
    }

    public void validarCriacaoAtivo(AtivoDTO dto, Long usuarioId) {
        if (repository.existsByUsuarioIdAndCodigo(usuarioId, dto.getCodigo())) {
            throw new IllegalArgumentException("Já existe um ativo cadastrado com este código para o usuário.");
        }
    }
}
