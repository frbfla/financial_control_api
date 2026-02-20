package br.com.financial_control_api.dto;

import br.com.financial_control_api.model.Usuario;

public class TokenResponse {
    private String token;
    private Usuario usuario;

    public TokenResponse() {
    }

    public TokenResponse(String token, Usuario usuario) {
        this.token = token;
        this.usuario = usuario;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
    
}
