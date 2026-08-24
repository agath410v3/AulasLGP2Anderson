package br.edu.ifsp.projeto_persistencia_chamadas.repository;

import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ChamadoRepository extends JpaRepository<Chamado, Long> {

}
