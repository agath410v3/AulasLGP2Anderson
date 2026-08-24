package br.edu.ifsp.projeto_persistencia_chamadas.controller;


import br.edu.ifsp.projeto_persistencia_chamadas.repository.ChamadoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ChamadoController {

    private final ChamadoRepository chamadoRepository;

    public ChamadoController(ChamadoRepository chamadoRepository){this.chamadoRepository = chamadoRepository;}


    @GetMapping("/chamados")
    public String listarChamados(Model model){

        model.addAttribute("chamados", chamadoRepository.findAll());

        return "chamados";

    }

    @GetMapping("/chamados/total")
    public String totalChamados(Model model){

        model.addAttribute("totalizante", chamadoRepository.count());

        return "total-chamados";

    }

    @GetMapping("/")
    public String inicio(){return "redirect:/chamados";}
}
