package br.edu.ifsp.projeto_persistencia_chamadas.service;

import br.edu.ifsp.projeto_persistencia_chamadas.model.Chamado;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class ExportacaoService {

    public byte[] exportarCsv(List<Chamado> chamados) {
        StringBuilder sb = new StringBuilder();
        sb.append('\uFEFF'); // BOM UTF-8 para Excel
        sb.append("ID;Titulo;Categoria;Status;Prioridade;Responsavel;Data Abertura;Registro Atendimento\n");

        for (Chamado c : chamados) {
            sb.append(c.getId()).append(";")
                    .append(escaparCsv(c.getTitulo())).append(";")
                    .append(escaparCsv(c.getCategoria())).append(";")
                    .append(escaparCsv(c.getStatus())).append(";")
                    .append(escaparCsv(c.getPrioridade())).append(";")
                    .append(escaparCsv(c.getResponsavel())).append(";")
                    .append(c.getDataAbertura() != null ? c.getDataAbertura() : "").append(";")
                    .append(escaparCsv(c.getRegistroAtendimento())).append("\n");
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private String escaparCsv(String valor) {
        if (valor == null) return "\"\"";
        String limpo = valor.replace("\"", "\"\"");
        if (limpo.startsWith("=") || limpo.startsWith("+") || limpo.startsWith("-") || limpo.startsWith("@")) {
            limpo = "'" + limpo;
        }
        return "\"" + limpo + "\"";
    }

    public byte[] exportarXlsx(List<Chamado> chamados) throws IOException {
        try (Workbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet("Chamados");
            Row header = sheet.createRow(0);
            String[] colunas = {"ID", "Título", "Categoria", "Status", "Prioridade", "Responsável", "Data Abertura", "Atendimento"};
            for (int i = 0; i < colunas.length; i++) {
                header.createCell(i).setCellValue(colunas[i]);
            }

            int rowIdx = 1;
            for (Chamado c : chamados) {
                Row row = sheet.createRow(rowIdx++);
                row.createCell(0).setCellValue(c.getId());
                row.createCell(1).setCellValue(c.getTitulo());
                row.createCell(2).setCellValue(c.getCategoria());
                row.createCell(3).setCellValue(c.getStatus());
                row.createCell(4).setCellValue(c.getPrioridade());
                row.createCell(5).setCellValue(c.getResponsavel());
                row.createCell(6).setCellValue(c.getDataAbertura() != null ? c.getDataAbertura().toString() : "");
                row.createCell(7).setCellValue(c.getRegistroAtendimento() != null ? c.getRegistroAtendimento() : "");
            }

            workbook.write(out);
            return out.toByteArray();
        }
    }

    public byte[] exportarPdf(List<Chamado> chamados) throws IOException {
        try (PDDocument doc = new PDDocument(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PDPage page = new PDPage(PDRectangle.A4);
            doc.addPage(page);

            PDPageContentStream content = new PDPageContentStream(doc, page);
            PDType1Font fontBold = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDType1Font fontRegular = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            float y = 780;
            content.beginText();
            content.setFont(fontBold, 14);
            content.newLineAtOffset(50, y);
            content.showText("Relatorio de Chamados Academicos - IFSP");
            content.endText();

            y -= 30;
            for (Chamado c : chamados) {
                if (y < 60) {
                    content.close();
                    page = new PDPage(PDRectangle.A4);
                    doc.addPage(page);
                    content = new PDPageContentStream(doc, page);
                    y = 780;
                }
                String linha = String.format("#%d | %s | Cat: %s | Status: %s | Prior: %s | Data: %s",
                        c.getId(), c.getTitulo(), c.getCategoria(), c.getStatus(), c.getPrioridade(),
                        c.getDataAbertura() != null ? c.getDataAbertura() : "-");

                content.beginText();
                content.setFont(fontRegular, 10);
                content.newLineAtOffset(50, y);
                content.showText(linha);
                content.endText();
                y -= 18;
            }

            content.close();
            doc.save(out);
            return out.toByteArray();
        }
    }
}