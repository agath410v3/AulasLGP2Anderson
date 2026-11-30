package br.edu.ifsp.projeto_persistencia_chamadas.factory;

import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoCadastroDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import java.time.LocalDate;

public class ChamadoFactory {

    public static Chamado criarNovoChamado(ChamadoCadastroDTO dto) {
        Chamado chamado = new Chamado();
        chamado.setTitulo(dto.getTitulo());
        chamado.setDescricao(dto.getDescricao());
        chamado.setCategoria(dto.getCategoria());
        chamado.setStatus("ABERTO");
        chamado.setDataAbertura(LocalDate.now());
        chamado.setResponsavel("Não atribuído");

        if ("Redes".equalsIgnoreCase(dto.getCategoria()) || "Sistemas".equalsIgnoreCase(dto.getCategoria())) {
            chamado.setPrioridade("ALTA");
        } else {
            chamado.setPrioridade("NORMAL");
        }
        return chamado;
    }
}
