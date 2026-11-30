package br.edu.ifsp.projeto_persistencia_chamadas.service;

import br.edu.ifsp.projeto_persistencia_chamadas.dto.RelatorioResumoDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.repository.ChamadoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class RelatorioService {

    private final ChamadoRepository chamadoRepository;

    public RelatorioService(ChamadoRepository chamadoRepository) {
        this.chamadoRepository = chamadoRepository;
    }

    public List<Chamado> filtrarChamados(String status, String categoria, String prioridade,
                                         String responsavel, LocalDate inicio, LocalDate fim) {
        if (inicio != null && fim != null && inicio.isAfter(fim)) {
            throw new IllegalArgumentException("A data inicial não pode ser posterior à data final.");
        }

        Specification<Chamado> filtro = Specification.unrestricted();
        if (status != null && !status.isBlank()) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(cb.upper(root.get("status")), status.trim().toUpperCase()));
        }
        if (categoria != null && !categoria.isBlank()) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(cb.upper(root.get("categoria")), categoria.trim().toUpperCase()));
        }
        if (prioridade != null && !prioridade.isBlank()) {
            filtro = filtro.and((root, query, cb) ->
                    cb.equal(cb.upper(root.get("prioridade")), prioridade.trim().toUpperCase()));
        }
        if (responsavel != null && !responsavel.isBlank()) {
            filtro = filtro.and((root, query, cb) ->
                    cb.like(cb.upper(root.get("responsavel")), "%" + responsavel.trim().toUpperCase() + "%"));
        }
        if (inicio != null) {
            filtro = filtro.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("dataAbertura"), inicio));
        }
        if (fim != null) {
            filtro = filtro.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("dataAbertura"), fim));
        }

        return chamadoRepository.findAll(filtro, Sort.by(Sort.Direction.ASC, "id"));
    }

    public RelatorioResumoDTO gerarRelatorio(String status, String categoria, String prioridade,
                                             String responsavel, LocalDate inicio, LocalDate fim) {
        List<Chamado> lista = filtrarChamados(status, categoria, prioridade, responsavel, inicio, fim);

        long abertos = lista.stream().filter(c -> "ABERTO".equalsIgnoreCase(c.getStatus())).count();
        long emAnalise = lista.stream().filter(c -> "EM_ANALISE".equalsIgnoreCase(c.getStatus())).count();
        long concluidos = lista.stream().filter(c -> "CONCLUIDO".equalsIgnoreCase(c.getStatus())).count();
        long outros = lista.size() - (abertos + emAnalise + concluidos);

        Map<String, Long> resumo = new LinkedHashMap<>();
        resumo.put("abertos", abertos);
        resumo.put("emAnalise", emAnalise);
        resumo.put("concluidos", concluidos);
        resumo.put("outros", outros);

        return new RelatorioResumoDTO(lista.size(), resumo, lista);
    }
}