package br.edu.ifsp.projeto_persistencia_chamadas.controller;

import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import br.edu.ifsp.projeto_persistencia_chamadas.service.ExportacaoService;
import br.edu.ifsp.projeto_persistencia_chamadas.service.RelatorioService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/relatorios/chamados")
public class RelatorioController {

    private final RelatorioService relatorioService;
    private final ExportacaoService exportacaoService;

    public RelatorioController(RelatorioService relatorioService, ExportacaoService exportacaoService) {
        this.relatorioService = relatorioService;
        this.exportacaoService = exportacaoService;
    }

    @GetMapping
    public ResponseEntity<?> consultarRelatorio(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String prioridade,
            @RequestParam(required = false) String responsavel,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
        try {
            return ResponseEntity.ok(
                    relatorioService.gerarRelatorio(status, categoria, prioridade, responsavel, inicio, fim));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/exportar/{formato}")
    public ResponseEntity<?> exportarRelatorio(
            @PathVariable String formato,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) String categoria,
            @RequestParam(required = false) String prioridade,
            @RequestParam(required = false) String responsavel,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim) {
        try {
            List<Chamado> chamados = relatorioService.filtrarChamados(
                    status, categoria, prioridade, responsavel, inicio, fim);

            byte[] conteudo;
            String contentType;
            String nomeArquivo;

            switch (formato.toLowerCase()) {
                case "csv" -> {
                    conteudo = exportacaoService.exportarCsv(chamados);
                    contentType = "text/csv; charset=UTF-8";
                    nomeArquivo = "relatorio-chamados.csv";
                }
                case "xlsx" -> {
                    conteudo = exportacaoService.exportarXlsx(chamados);
                    contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
                    nomeArquivo = "relatorio-chamados.xlsx";
                }
                case "pdf" -> {
                    conteudo = exportacaoService.exportarPdf(chamados);
                    contentType = MediaType.APPLICATION_PDF_VALUE;
                    nomeArquivo = "relatorio-chamados.pdf";
                }
                default -> {
                    return ResponseEntity.badRequest().body("Formato inválido. Utilize: csv, xlsx ou pdf.");
                }
            }

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + nomeArquivo)
                    .contentType(MediaType.parseMediaType(contentType))
                    .contentLength(conteudo.length)
                    .body(conteudo);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erro ao gerar arquivo: " + e.getMessage());
        }
    }
}