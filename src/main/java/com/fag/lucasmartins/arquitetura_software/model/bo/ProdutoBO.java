package com.fag.lucasmartins.arquitetura_software.model.bo;

public class ProdutoBO {

    private static final double PRECO_MINIMO_PREMIUM = 100.0;
    private static final double DESCONTO_ATACADO = 0.10;
    private static final int ESTOQUE_MINIMO_ATACADO = 50;

    private Long id;
    private String nome;
    private Double preco;
    private Integer estoque;
    private Double precoFinal;

    public ProdutoBO() {
    }

    public ProdutoBO(Long id, String nome, Double preco, Integer estoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public ProdutoBO(Long id, String nome, Double preco, Integer estoque, Double precoFinal) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.precoFinal = precoFinal;
    }

    public boolean isProdutoPremium() {
        return nome != null && nome.toLowerCase().contains("premium");
    }

    public boolean isEstoqueParaAtacado() {
        return estoque != null && estoque >= ESTOQUE_MINIMO_ATACADO;
    }

    public void validarProdutoPremium() {
        if (isProdutoPremium() && preco < PRECO_MINIMO_PREMIUM) {
            throw new IllegalArgumentException(
                "Erro: Produtos Premium não podem custar menos de R$ 100,00."
            );
        }
    }

    public void calcularPrecoFinal() {
        if (isEstoqueParaAtacado()) {
            this.precoFinal = preco - (preco * DESCONTO_ATACADO);
        } else {
            this.precoFinal = preco;
        }
    }

    public void aplicarRegrasNegocio() {
        validarProdutoPremium();
        calcularPrecoFinal();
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

    public Integer getEstoque() {
        return estoque;
    }

    public void setEstoque(Integer estoque) {
        this.estoque = estoque;
    }

    public Double getPrecoFinal() {
        return precoFinal;
    }

    public void setPrecoFinal(Double precoFinal) {
        this.precoFinal = precoFinal;
    }
}