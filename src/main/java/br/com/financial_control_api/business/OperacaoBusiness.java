package br.com.financial_control_api.business;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.springframework.stereotype.Service;

import br.com.financial_control_api.dto.OperacaoDTO;
import br.com.financial_control_api.enumeration.TipoOperacao;
import br.com.financial_control_api.model.Ativo;
import br.com.financial_control_api.model.Operacao;
import br.com.financial_control_api.repository.AtivoRepository;
import br.com.financial_control_api.repository.OperacaoRepository;
import jakarta.persistence.EntityNotFoundException;

@Service
public class OperacaoBusiness {

    private final OperacaoRepository operacaoRepository;
    private final AtivoRepository ativoRepository;

    public OperacaoBusiness(OperacaoRepository operacaoRepository, AtivoRepository ativoRepository) {
        this.operacaoRepository = operacaoRepository;
        this.ativoRepository = ativoRepository;
    }

    public void validarOperacao(OperacaoDTO dto) {
        if (dto.getQuantidade().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Quantidade deve ser positiva");
        }
        if (dto.getPrecoUnitario().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Preço unitário deve ser positivo");
        }
        
        if (dto.getTipo() == TipoOperacao.VENDA) {
            Ativo ativo = ativoRepository.findById(dto.getAtivoId())
                    .orElseThrow(() -> new EntityNotFoundException("Ativo não encontrado"));
            
            BigDecimal quantidadeAtual = ativo.getQuantidade() != null ? ativo.getQuantidade() : BigDecimal.ZERO;
            
            if (quantidadeAtual.compareTo(dto.getQuantidade()) < 0) {
                 throw new IllegalArgumentException("Saldo insuficiente para venda. Saldo atual: " + quantidadeAtual);
            }
        }
    }

    public void recalcularPosicaoAtivo(Ativo ativo, Long usuarioId) {
        List<Operacao> operacoes = operacaoRepository.buscarOperacaoesAtivoUsuario(ativo.getId(), usuarioId);
        
        BigDecimal quantidade = BigDecimal.ZERO;
        BigDecimal precoMedio = BigDecimal.ZERO;
        
        for (Operacao op : operacoes) {
            if (op.getTipo() == TipoOperacao.COMPRA) {
                BigDecimal valorTotalAtual = quantidade.multiply(precoMedio);
                BigDecimal valorCompra = op.getQuantidade().multiply(op.getPrecoUnitario());
                quantidade = quantidade.add(op.getQuantidade());
                
                if (quantidade.compareTo(BigDecimal.ZERO) > 0) {
                     precoMedio = valorTotalAtual.add(valorCompra).divide(quantidade, RoundingMode.HALF_EVEN);
                }
            } else if (op.getTipo() == TipoOperacao.VENDA) {
                quantidade = quantidade.subtract(op.getQuantidade());
            }
        }
        
        if (quantidade.compareTo(BigDecimal.ZERO) == 0) {
            precoMedio = BigDecimal.ZERO;
        } else if (quantidade.compareTo(BigDecimal.ZERO) < 0) {
            quantidade = BigDecimal.ZERO; 
            precoMedio = BigDecimal.ZERO;
        }

        ativo.setQuantidade(quantidade);
        ativo.setPrecoMedio(precoMedio);
        ativoRepository.save(ativo);
    }
}
