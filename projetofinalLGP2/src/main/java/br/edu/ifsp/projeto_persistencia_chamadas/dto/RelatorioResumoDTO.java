package br.edu.ifsp.projeto_persistencia_chamadas.dto;

import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import java.util.List;
import java.util.Map;

public class RelatorioResumoDTO {
    private long total;
    private Map<String, Long> resumo;
    private List<Chamado> dados;

    public RelatorioResumoDTO(long total, Map<String, Long> resumo, List<Chamado> dados) {
        this.total = total;
        this.resumo = resumo;
        this.dados = dados;
    }

    public long getTotal() { return total; }
    public Map<String, Long> getResumo() { return resumo; }
    public List<Chamado> getDados() { return dados; }
}