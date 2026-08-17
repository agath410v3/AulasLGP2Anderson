package br.edu.ifsp.lgp2.controller;

import br.edu.ifsp.lgp2.model.Chamado;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {
    @GetMapping("/")
    public String inicio(Model model){

        model.addAttribute("titulo", "Sistema de gestão de chamados academicos");

        model.addAttribute("mensagem",
                "Bem vindo a primeira pagina MVC com spring boot\n" +
                        "Nome do Aluno(a): Agatha Lovelace dos Santos Floriani");

        return "index";
    }

    private List<Chamado> obterChamados() {
        List<Chamado> listChamados = new ArrayList<>();

        listChamados.add(new Chamado(
                1L,
                "Problema tecnico",
                "computador da bancada 1 não esta ligando",
                "suporte tecnico",
                "Em ANALISE",
                "ALTA"
        ));
        listChamados.add(new Chamado(
                2L,
                "Solicitação de declaração",
                "Preciso de uma declaração de matricula atualizado",
                "Matricula",
                "Em ANALISE",
                "MEDIA"
        ));
        listChamados.add(new Chamado(
                3L,
                "Ajuste de matrícula",
                "Matricula inclusa na disciplina na Linguagem de Programação 2",
                "Matricula",
                "CONCLUIDO",
                "URGENTE"
        ));
        listChamados.add(new Chamado(
                4L,
                "Ajuste de matrícula",
                "Matricula inclusa na disciplina na Engenharia de Software 4",
                "Matricula",
                "CONCLUIDO",
                "ALTA"
        ));

        return listChamados;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        List<Chamado> chamados = obterChamados(); // Recupera a lista

        int total = chamados.size();
        int abertos = 0;
        int emAnalise = 0;
        int concluidos = 0;

        for (Chamado chamado : chamados) {
            if (chamado.getStatus().equalsIgnoreCase("ABERTO")) {
                abertos++;
            } else if (chamado.getStatus().equalsIgnoreCase("EM ANALISE")) {
                emAnalise++;
            } else if (chamado.getStatus().equalsIgnoreCase("CONCLUIDO")) {
                concluidos++;
            }
        }

        model.addAttribute("total", total);
        model.addAttribute("abertos", abertos);
        model.addAttribute("em Analise", emAnalise);
        model.addAttribute("concluidos", concluidos);

        return "dashboard";
    }


    @GetMapping("/prioridades")
    public String prioridades(Model model){

        model.addAttribute("chamados", obterChamados());

        return "prioridades";
    }

    @GetMapping("/orientações")
    public String orientacoes(Model model){

        model.addAttribute("mensagem",
                "Instruções para o usuário: Consulte os chamados acadêmicos no dashboard ou no setor de prioridades do site e espere seu resultado")

        return "orientações";
    }
}