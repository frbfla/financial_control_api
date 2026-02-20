package br.com.financial_control_api.dto;

import java.math.BigDecimal;

import br.com.financial_control_api.enumeration.TipoAtivo;
import br.com.financial_control_api.model.Ativo;
import br.com.financial_control_api.model.Usuario;

public class AtivoDTO {
    private Long id;
    private String codigo;
    private String nome;
    private String tipo;
    private BigDecimal quantidade;
    private BigDecimal precoMedio;
    private Usuario usuario;

    public AtivoDTO() {
    }

    public AtivoDTO(Long id, String codigo, String nome, String tipo, BigDecimal quantidade, BigDecimal precoMedio, Usuario usuario) {
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.tipo = tipo;
        this.quantidade = quantidade;
        this.precoMedio = precoMedio;
        this.usuario = usuario;
    }

    public AtivoDTO(Ativo ativo) {
        this.id = ativo.getId();
        this.codigo = ativo.getCodigo();
        this.nome = ativo.getNome();
        this.tipo = ativo.getTipo().getDescricao();
        this.quantidade = ativo.getQuantidade();
        this.precoMedio = ativo.getPrecoMedio();
        this.usuario = ativo.getUsuario();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(BigDecimal quantidade) {
        this.quantidade = quantidade;
    }

    public BigDecimal getPrecoMedio() {
        return precoMedio;
    }

    public void setPrecoMedio(BigDecimal precoMedio) {
        this.precoMedio = precoMedio;
    }
    
    public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public Ativo toEntity() {
        return new Ativo(this.id, this.codigo, this.nome,
        		TipoAtivo.getEnumByDescricao(this.tipo), this.quantidade, this.precoMedio, this.usuario);
    }
}
