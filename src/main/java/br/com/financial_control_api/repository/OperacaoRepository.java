package br.com.financial_control_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.financial_control_api.model.Operacao;

public interface OperacaoRepository extends JpaRepository<Operacao, Long> {

	@Query("FROM Operacao o Where o.ativo.id = :ativoId and o.usuario.id = :usuarioId ORDER BY o.data ASC")
	List<Operacao> buscarOperacaoesAtivoUsuario(Long ativoId, Long usuarioId);
}