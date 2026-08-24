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
						"ala",
						"ala"
				));
				chamadoRepository.save(new Chamado(
							"A2",
							"O computador da bancada 3 não está ligado",
							"Suporte técnico",
							"ABERTO",
							"ala",
							"ala"
				));
				chamadoRepository.save(new Chamado(
								"A3",
								"O computador da bancada 3 não está ligado",
								"Suporte técnico",
								"ABERTO",
								"ala",
								"ala"
				));
			}
		};
	}}