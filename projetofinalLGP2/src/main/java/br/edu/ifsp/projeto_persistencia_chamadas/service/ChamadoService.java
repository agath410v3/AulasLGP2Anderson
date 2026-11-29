package br.edu.ifsp.projeto_persistencia_chamadas.service;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoCadastroDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.factory.ChamadoFactory;
import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.repository.ChamadoRepository;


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
    
    public Chamado salvarNovoChamado(ChamadoCadastroDTO dto) {
        // Cria uma Entity vazia para ser persistida.
        Chamado chamado = new Chamado();
        // Copia para a Entity os dados recebidos no DTO.
        chamado.setTitulo(dto.getTitulo());
        chamado.setDescricao(dto.getDescricao());
        chamado.setCategoria(dto.getCategoria());
        // A Factory define status, prioridade, responsável e datas.
        chamado = ChamadoFactory.criarChamado(chamado);
        return chamadoRepository.save(chamado);
}
}