package br.com.financial_control_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.financial_control_api.business.OperacaoBusiness;
import br.com.financial_control_api.dto.OperacaoDTO;
import br.com.financial_control_api.model.Ativo;
import br.com.financial_control_api.model.Operacao;
import br.com.financial_control_api.model.Usuario;
import br.com.financial_control_api.repository.AtivoRepository;
import br.com.financial_control_api.repository.OperacaoRepository;
import br.com.financial_control_api.repository.UsuarioRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class OperacaoService {

    private final OperacaoRepository repository;
    private final UsuarioRepository usuarioRepository;
    private final AtivoRepository ativoRepository;
    private final OperacaoBusiness operacaoBusiness;

    public OperacaoService(OperacaoRepository repository, UsuarioRepository usuarioRepository, AtivoRepository ativoRepository, OperacaoBusiness operacaoBusiness) {
        this.repository = repository;
        this.usuarioRepository = usuarioRepository;
        this.ativoRepository = ativoRepository;
        this.operacaoBusiness = operacaoBusiness;
    }

    public List<OperacaoDTO> listar() {
        return repository.findAll().stream()
                .map(OperacaoDTO::new)
                .collect(Collectors.toList());
    }

    public OperacaoDTO buscarPorId(Long id) {
        Operacao operacao = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Operacao não encontrada"));
        return new OperacaoDTO(operacao);
    }

    @Transactional
    public OperacaoDTO criar(OperacaoDTO dto) {
        operacaoBusiness.validarOperacao(dto);

        Operacao operacao = converterParaEntidade(dto);
        operacao = repository.save(operacao);
        
        operacaoBusiness.recalcularPosicaoAtivo(operacao.getAtivo(), operacao.getUsuario().getId());
        
        return new OperacaoDTO(operacao);
    }

    @Transactional
    public OperacaoDTO atualizar(Long id, OperacaoDTO dto) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Operacao não encontrada");
        }
        
        operacaoBusiness.validarOperacao(dto);

        Operacao operacao = converterParaEntidade(dto);
        operacao.setId(id);
        operacao = repository.save(operacao);
        
        operacaoBusiness.recalcularPosicaoAtivo(operacao.getAtivo(), operacao.getUsuario().getId());
        
        return new OperacaoDTO(operacao);
    }

    @Transactional
    public void remover(Long id) {
        Operacao operacao = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Operacao não encontrada"));
        
        repository.deleteById(id);
        
        operacaoBusiness.recalcularPosicaoAtivo(operacao.getAtivo(), operacao.getUsuario().getId());
    }

    private Operacao converterParaEntidade(OperacaoDTO dto) {
        Operacao operacao = new Operacao();
        operacao.setId(dto.getId());
        operacao.setTipo(dto.getTipo());
        operacao.setQuantidade(dto.getQuantidade());
        operacao.setPrecoUnitario(dto.getPrecoUnitario());
        operacao.setData(dto.getData());

        if (dto.getUsuarioId() != null) {
            Usuario usuario = usuarioRepository.findById(dto.getUsuarioId())
                    .orElseThrow(() -> new EntityNotFoundException("Usuario não encontrado"));
            operacao.setUsuario(usuario);
        }

        if (dto.getAtivoId() != null) {
            Ativo ativo = ativoRepository.findById(dto.getAtivoId())
                    .orElseThrow(() -> new EntityNotFoundException("Ativo não encontrado"));
            operacao.setAtivo(ativo);
        }

        return operacao;
    }
}