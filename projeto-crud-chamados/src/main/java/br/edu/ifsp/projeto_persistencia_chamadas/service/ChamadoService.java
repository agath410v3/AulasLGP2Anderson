package br.edu.ifsp.projeto_persistencia_chamadas.service;
import br.edu.ifsp.projeto_persistencia_chamadas.factory.ChamadoFactory;
import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.repository.ChamadoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;


@Service
public class ChamadoService {
    private final ChamadoRepository chamadoRepository;
    public ChamadoService(ChamadoRepository chamadoRepository) {
        this.chamadoRepository = chamadoRepository;
    }
    public List<Chamado> listarTodos() {
        return chamadoRepository.findAll();
    }
    public Chamado buscarPorId(Long id) {
        return chamadoRepository.findById(id).orElse(null);
    }
    public Chamado salvar(Chamado chamado) {
        if (chamado.getId() == null) {
            chamado = ChamadoFactory.criarChamado(chamado);
        } else {
            chamado.setDataAtualizacao(LocalDate.now());
        }
        return chamadoRepository.save(chamado);
    }
}