package models;

public class Produto {
    private String nome;
    private double preco;
    private String codigodebarra;

    public void exibirDetalhes(){
        System.out.println("nome: "+this.nome);
        System.out.println("preço: "+preco);
        System.out.println("cidigo de barras: "+codigodebarra);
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

    public String getCodigodebarra() {
        return codigodebarra;
    }

    public void setCodigodebarra(String codigodebarra) {
        this.codigodebarra = codigodebarra;
    }
}
