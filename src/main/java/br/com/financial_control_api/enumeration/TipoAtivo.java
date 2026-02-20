package br.com.financial_control_api.enumeration;

public enum TipoAtivo {
    RENDA_FIXA("RENDA FIXA"),
    FII("FII"),
    REIT("REIT"),
    STOCK("STOCK"),
    ACAO("ACAO"),
    CRIPTO("CRIPTO");

	public String descricao;
	
	TipoAtivo(String descricao) {
		this.descricao = descricao;
	}
	
	public String getDescricao() {
		return descricao;
	}
	
	public static TipoAtivo getEnumByDescricao(String descricao){
		for (TipoAtivo grupo : TipoAtivo.values()) {
			if (grupo.getDescricao().equals(descricao)) {
				return grupo;
			}
		}
		return null;
	}
}