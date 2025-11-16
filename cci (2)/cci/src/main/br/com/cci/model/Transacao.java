package br.com.cci.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transacao {
    private String id; // CHAR(15) do MySQL (TRA...)
    private String usuarioId;
    private String tipo; // "RECEITA" ou "DESPESA"
    private BigDecimal valor;
    private LocalDate dataTransacao;
    private String descricao;
    private String categoria;

    public Transacao() {}

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUsuarioId() { return usuarioId; }
    public void setUsuarioId(String usuarioId) { this.usuarioId = usuarioId; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public LocalDate getDataTransacao() { return dataTransacao; }
    public void setDataTransacao(LocalDate dataTransacao) { this.dataTransacao = dataTransacao; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
}