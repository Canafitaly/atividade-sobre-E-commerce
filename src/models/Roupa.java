package models;

public class Roupa extends Produto{
    private String tamanho, material;

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public void exibirDetalhes() {
        super.exibirDetalhes();

        System.out.println("tamanho: "+this.tamanho);
        System.out.println("material: "+this.material);
    }
}

