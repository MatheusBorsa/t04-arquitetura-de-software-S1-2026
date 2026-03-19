package com.fag.lucasmartins.arquitetura_software.model.repository.entity;

public class ProdutoEntity {

    private Long id;
    private String nome;
    private Double preco;
    private Double precoFinal;
    private Integer estoque;

    public ProdutoEntity() {
    }

    public ProdutoEntity(Long id, String nome, Double preco, Double precoFinal, Integer estoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.precoFinal = precoFinal;
        this.estoque = estoque;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Double getPrecoFinal() {
        return precoFinal;
    }

    public void setPrecoFinal(Double precoFinal) {
        this.precoFinal = precoFinal;
    }

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }
}