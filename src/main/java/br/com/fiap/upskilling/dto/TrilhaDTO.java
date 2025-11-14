package br.com.fiap.upskilling.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class TrilhaDTO {

    @NotBlank(message = "Título é obrigatório")
    @Size(min = 5, max = 200)
    private String titulo;

    @NotBlank(message = "Descrição é obrigatória")
    private String descricao;

    @Min(value = 1, message = "Carga horária mínima é 1 hora")
    private Integer cargaHoraria;

    @NotBlank(message = "Nível é obrigatório")
    private String nivel;

    @NotBlank(message = "Categoria é obrigatória")
    private String categoria;

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public Integer getCargaHoraria() { return cargaHoraria; }
    public void setCargaHoraria(Integer cargaHoraria) { 
        this.cargaHoraria = cargaHoraria; 
    }
    
    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }
    
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}