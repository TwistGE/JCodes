package model;

public class Livro extends Produto{
    private String autor;

    @Override
    public void calcularPrecoVenda(){
        double valor = getPrecoCusto();
        valor *= 1.15;
        setPrecoVenda(valor);
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }
}
