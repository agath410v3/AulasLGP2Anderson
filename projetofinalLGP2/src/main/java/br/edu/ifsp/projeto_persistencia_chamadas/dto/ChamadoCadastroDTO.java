package br.edu.ifsp.projeto_persistencia_chamadas.dto;

public class ChamadoCadastroDTO {
 
    private String titulo;
    private String descricao;
    private String categoria;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}
