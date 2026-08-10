package br.edu.ifsp.lgp2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HomeController {

    @GetMapping("/")
    public String inicio(){
        return "Bem-vindo ao primeiro projeto Spring Boot da diciplina LGP2!:@!";
    }

    @GetMapping("/disciplina")
    public String disciplina(){
        return "Linguagem de Programação 2 - Introdução ao Spring Boot";

    }

    @GetMapping("/projeto")
    public String projeto(){
        return "Projeto de Semestre: Sistema de Gestão de Chamados Acadêmicos";
    }
    @GetMapping("/aluno")
    public String aluno(){
        return "Aluno(a): Agatha Lovelace dos Santos Floriani";
    }
    @GetMapping("/status")
    public String status(){
        return "Projeto\n" +
                "Spring Boot executando corretamente.";
    }


}

