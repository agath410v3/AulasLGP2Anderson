package br.edu.ifsp.projeto_persistencia_chamadas.repository;

import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.List;

public interface ChamadoRepository extends JpaRepository<Chamado, Long>, JpaSpecificationExecutor<Chamado> {
    List<Chamado> findByStatus(String status);
}