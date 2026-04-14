package br.com.ecommerce.models;

public class Produto {
    private String nome;
    private double preco;
    private Long id;
    private String imagemURL;
    private String descricao;

    public Produto() {}

    public Produto(String nome, double preco, Long id,String imagemURL, String descricao){
        this.nome = nome;
        this.preco = preco;
        this.id = id;
        this.imagemURL = imagemURL;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getImagemURL() {
        return imagemURL;
    }

    public void setImagemURL(String imagemURL) {
        this.imagemURL = imagemURL;
    }

    public String getDescricao() {return descricao;}
}
