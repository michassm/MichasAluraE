package Livraria;

public class Livro implements Calculavel{
    private String autor;

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    private double preco;

    @Override
    public double calcularPrecoFinal() {

        return preco * 0.9;
    }
}
