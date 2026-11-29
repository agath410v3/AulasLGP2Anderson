package br.edu.ifsp.projeto_persistencia_chamadas.controller;

import br.edu.ifsp.projeto_persistencia_chamadas.dto.ChamadoCadastroDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.dto.LoginDTO;
import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.repository.ChamadoRepository;
import br.edu.ifsp.projeto_persistencia_chamadas.service.ChamadoService;
import br.edu.ifsp.projeto_persistencia_chamadas.service.UsuarioService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.LocalDate;


@Component 
public class AuthInterceptor implements HandlerInterceptor{
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        boolean autenticado = session != null && session.getAttribute("usuarioLogado") != null;
        if (!autenticado) {
            response.sendRedirect("/login");
            return false;
        }
        return true;
    }
}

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
        model.addAttribute("chamados", chamadoService.listarTodos());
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


@PostMapping("/chamados/salvar") public String salvar(@ModelAttribute ChamadoCadastroDTO dto, RedirectAttributes redirectAttributes) {
// O Controller recebe os dados do formulário em um DTO.
// A conversão para Entity será feita no Service.
    chamadoService.salvarNovoChamado(dto);
    redirectAttributes.addFlashAttribute("mensagemSucesso", "Chamado salvo com sucesso.");
    return "redirect:/chamados";
}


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

@PostMapping("/login") public String autenticar(@ModelAttribute LoginDTO loginDTO, HttpSession session, Model model) {
    if (!usuarioService.autenticar(loginDTO.getUsuario(), loginDTO.getSenha()))
    {
        model.addAttribute("erro", "Usuário ou senha inválidos.");
        return "login";
    }
    session.setAttribute("usuarioLogado", loginDTO.getUsuario());
    return "redirect:/area-restrita";
    }
}
