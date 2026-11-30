package br.edu.ifsp.projeto_persistencia_chamadas.controller;

import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoAtualizacaoDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoCadastroDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.service.ChamadoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ChamadoController {

    private final ChamadoService chamadoService;

    public ChamadoController(ChamadoService chamadoService) {
        this.chamadoService = chamadoService;
    }

    @GetMapping({"/", "/chamados"})
    public String listar(Model model) {
        model.addAttribute("chamados", chamadoService.listarTodos());
        return "chamados/lista";
    }

    @GetMapping("/chamados/novo")
    public String novo(Model model) {
        model.addAttribute("chamado", new ChamadoCadastroDTO());
        return "chamados/formulario";
    }

    @PostMapping("/chamados/salvar")
    public String salvar(@ModelAttribute ChamadoCadastroDTO dto, RedirectAttributes redirectAttributes) {
        chamadoService.salvarNovoChamado(dto);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Chamado cadastrado com sucesso.");
        return "redirect:/chamados";
    }

    @GetMapping("/chamados/detalhes/{id}")
    public String detalhes(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Chamado chamado = chamadoService.buscarPorId(id);
        if (chamado == null) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Chamado não encontrado.");
            return "redirect:/chamados";
        }
        model.addAttribute("chamado", chamado);
        return "chamados/detalhes";
    }

    @GetMapping("/chamados/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Chamado chamado = chamadoService.buscarPorId(id);
        if (chamado == null) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Chamado não encontrado.");
            return "redirect:/chamados";
        }
        model.addAttribute("chamado", chamado);
        return "chamados/editar";
    }

    @PostMapping("/chamados/atualizar/{id}")
    public String atualizar(@PathVariable Long id,
                            @ModelAttribute ChamadoAtualizacaoDTO dto,
                            RedirectAttributes redirectAttributes) {
        Chamado atualizado = chamadoService.atualizarDados(id, dto);
        if (atualizado == null) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Chamado não encontrado para atualização.");
        } else {
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Chamado atualizado com sucesso.");
        }
        return "redirect:/chamados";
    }

    @GetMapping("/chamados/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (!chamadoService.existe(id)) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Chamado não encontrado para exclusão.");
            return "redirect:/chamados";
        }
        chamadoService.excluir(id);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Chamado excluído com sucesso.");
        return "redirect:/chamados";
    }
}