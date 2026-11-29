package br.edu.ifsp.projeto_persistencia_chamadas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;


public interface ChamadoRepository extends JpaRepository<Chamado, Long> {
    List<Chamado> findbyStatus(String status);
}
