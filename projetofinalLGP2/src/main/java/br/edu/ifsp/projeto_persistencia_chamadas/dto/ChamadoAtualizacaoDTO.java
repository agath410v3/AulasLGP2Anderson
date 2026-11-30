package br.edu.ifsp.projeto_persistencia_chamadas.dto;

public class ChamadoAtualizacaoDTO {
    private String titulo;
    private String descricao;
    private String categoria;
    private String status;
    private String prioridade;
    private String responsavel;
    private String registroAtendimento;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getPrioridade() { return prioridade; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }
    public String getResponsavel() { return responsavel; }
    public void setResponsavel(String responsavel) { this.responsavel = responsavel; }
    public String getRegistroAtendimento() { return registroAtendimento; }
    public void setRegistroAtendimento(String registroAtendimento) { this.registroAtendimento = registroAtendimento; }
}