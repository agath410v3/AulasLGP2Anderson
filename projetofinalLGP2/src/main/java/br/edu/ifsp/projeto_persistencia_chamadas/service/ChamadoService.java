package br.edu.ifsp.projeto_persistencia_chamadas.service;

import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoAtualizacaoDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoCadastroDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.factory.ChamadoFactory;
import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.repository.ChamadoRepository;
import org.springframework.stereotype.Service;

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

    public boolean existe(Long id) {
        return chamadoRepository.existsById(id);
    }

    public Chamado salvarNovoChamado(ChamadoCadastroDTO dto) {
        Chamado chamado = ChamadoFactory.criarNovoChamado(dto);
        return chamadoRepository.save(chamado);
    }

    public Chamado atualizarDados(Long id, ChamadoAtualizacaoDTO dto) {
        Chamado existente = buscarPorId(id);
        if (existente == null) {
            return null;
        }
        if (dto.getTitulo() != null && !dto.getTitulo().isBlank()) existente.setTitulo(dto.getTitulo());
        if (dto.getDescricao() != null && !dto.getDescricao().isBlank()) existente.setDescricao(dto.getDescricao());
        if (dto.getCategoria() != null && !dto.getCategoria().isBlank()) existente.setCategoria(dto.getCategoria());
        if (dto.getStatus() != null && !dto.getStatus().isBlank()) existente.setStatus(dto.getStatus());
        if (dto.getPrioridade() != null && !dto.getPrioridade().isBlank()) existente.setPrioridade(dto.getPrioridade());
        if (dto.getResponsavel() != null && !dto.getResponsavel().isBlank()) existente.setResponsavel(dto.getResponsavel());
        if (dto.getRegistroAtendimento() != null) existente.setRegistroAtendimento(dto.getRegistroAtendimento());

        return chamadoRepository.save(existente);
    }

    public void excluir(Long id) {
        chamadoRepository.deleteById(id);
    }
}