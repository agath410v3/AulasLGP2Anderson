package br.edu.ifsp.projeto_persistencia_chamadas;

import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.repository.ChamadoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProjetoPersistenciaChamadasApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjetoPersistenciaChamadasApplication.class, args);
	}


	@Bean
	public CommandLineRunner carregarDadosIniciais(ChamadoRepository chamadoRepository) {
		return args -> {

			if (chamadoRepository.count() == 0) {
				chamadoRepository.save(new Chamado(
						"Problema no laboratório",
						"O computador da bancada 3 não está ligado",
						"Suporte técnico",
						"ABERTO",
						"MÉDIA",
						"DEPARTAMENTO DE TI"
				));
				chamadoRepository.save(new Chamado(
							"Porta quebrada na sala 103",
							"A porta caiu no chão.",
							"Suporte Técnico",
							"ABERTO",
							"ALTA",
							"Escola"
				));
				chamadoRepository.save(new Chamado(
								"Mesa rabiscada",
								"A mesa da sala 123-02 foi pintada de canetinha",
								"Limpeza",
								"ABERTO",
								"BAIXA",
								"Empresa que limpa a escola"
				));
				chamadoRepository.save(new Chamado(
						"Computador deu pane",
						"O computador da bancada 3 não está ligado",
						"Suporte técnico",
						"FECHADO",
						"ALTA",
						"DEPARTAMENTO DE TI"
				));
				chamadoRepository.save(new Chamado(
						"Ajuste de matrícula",
						"Solicito inclusão na disciplina de Linguagem de Programação 2",
						"Matricula",
						"CONCLUIDO",
						"ALTA",
						"COORDENADOR_DO_CURSO"
				));
			}
		};
	}}