package br.com.financial_control_api.repository;

import java.util.Collection;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import br.com.financial_control_api.model.Ativo;

public interface AtivoRepository extends JpaRepository<Ativo, Long> {

	@Query("FROM Ativo ativo Where ativo.usuario.id = :idUsuario and ativo.quantidade > 0 ")
	Collection<Ativo> buscarCarteira(Long idUsuario);

	boolean existsByUsuarioIdAndCodigo(Long usuarioId, String codigo);
}