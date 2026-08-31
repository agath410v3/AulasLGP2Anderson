package br.edu.ifsp.projeto_persistencia_chamadas.controller;


import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.repository.ChamadoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalTime;


@Controller
public class ChamadoController {

    private final ChamadoRepository chamadoRepository;

    /*
     * Injeção de dependência via construtor.
     * O Spring entrega automaticamente um ChamadoRepository para o Controller.
     */
    public ChamadoController(ChamadoRepository chamadoRepository) {
        this.chamadoRepository = chamadoRepository;
    }

    /*
     * READ: lista todos os chamados cadastrados no banco.
     */
    @GetMapping({"/", "/chamados"})
    public String listar(Model model) {
        model.addAttribute("chamados", chamadoRepository.findAll());
        return "chamados/lista";
    }

    /*
     * CREATE: abre o formulário para cadastrar um novo chamado.
     * Enviamos um objeto Chamado vazio para o Thymeleaf preencher os campos.
     */
    @GetMapping("/chamados/novo")
    public String novo(Model model) {
        Chamado chamado = new Chamado();
        chamado.setDataAbertura(LocalDate.now());
        model.addAttribute("chamado", chamado);
        return "chamados/formulario";
    }

    /*
     * CREATE/UPDATE: salva um novo chamado ou atualiza um chamado existente.
     *
     * @ModelAttribute monta um objeto Chamado com os dados enviados pelo formulário.
     * Se o objeto tiver ID, o save() atualiza. Se não tiver ID, o save() cadastra.
     */
    @PostMapping("/chamados/salvar")
    public String salvar(@ModelAttribute Chamado chamado, RedirectAttributes redirectAttributes) {

        /*
         * Validação simples no Controller.
         * Em aulas futuras, isso pode ser substituído por Bean Validation.
         */
        if (chamado.getTitulo() == null || chamado.getTitulo().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("mensagemErro", "O título do chamado é obrigatório.");
            return "redirect:/chamados/novo";
        }

        if (chamado.getDescricao() == null || chamado.getDescricao().trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("mensagemErro", "A descrição do chamado é obrigatória.");
            return "redirect:/chamados/novo";
        }

        chamadoRepository.save(chamado);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Chamado salvo com sucesso.");

        return "redirect:/chamados";
    }

    /*
     * UPDATE: abre o formulário preenchido com os dados do chamado escolhido.
     * @PathVariable pega o ID diretamente da URL.
     */
    @GetMapping("/chamados/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Chamado chamado = chamadoRepository.findById(id).orElse(null);

        if (chamado == null) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Chamado não encontrado.");
            return "redirect:/chamados";
        }

        model.addAttribute("chamado", chamado);
        return "chamados/formulario";
    }

    /*
     * DELETE: exclui o chamado pelo ID recebido na URL.
     */
    @GetMapping("/chamados/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {

        if (!chamadoRepository.existsById(id)) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Chamado não encontrado para exclusão.");
            return "redirect:/chamados";
        }

        chamadoRepository.deleteById(id);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Chamado excluído com sucesso.");

        return "redirect:/chamados";
    }

    @GetMapping("/chamados/detalhes")
        public String detalhe(Model model){

        return "redirect:/detalhes";
    }
}
