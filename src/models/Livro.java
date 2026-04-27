package models;

public class Livro extends Produto {
    private String altor, isbn;

    public String getAltor() {
        return altor;
    }

    public void setAltor(String altor) {
        this.altor = altor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();
        System.out.println("Altor do livro: "+this.altor);
        System.out.println("ISBN: "+this.isbn);
    }

}
