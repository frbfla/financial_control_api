package br.com.financial_control_api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import br.com.financial_control_api.enumeration.TipoOperacao;
import br.com.financial_control_api.model.Operacao;

public class OperacaoDTO {
    private Long id;
    private Long usuarioId;
    private Long ativoId;
    private TipoOperacao tipo;
    private BigDecimal quantidade;
    private BigDecimal precoUnitario;
    private LocalDateTime data;

    public OperacaoDTO() {
    }

    public OperacaoDTO(Long id, Long usuarioId, Long ativoId, TipoOperacao tipo, BigDecimal quantidade, BigDecimal precoUnitario, LocalDateTime data) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.ativoId = ativoId;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.data = data;
    }

    public OperacaoDTO(Operacao operacao) {
        this.id = operacao.getId();
        this.usuarioId = operacao.getUsuario() != null ? operacao.getUsuario().getId() : null;
        this.ativoId = operacao.getAtivo() != null ? operacao.getAtivo().getId() : null;
        this.tipo = operacao.getTipo();
        this.quantidade = operacao.getQuantidade();
        this.precoUnitario = operacao.getPrecoUnitario();
        this.data = operacao.getData();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getAtivoId() {
        return ativoId;
    }

    public void setAtivoId(Long ativoId) {
        this.ativoId = ativoId;
    }

    public TipoOperacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoOperacao tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(BigDecimal precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }
}
