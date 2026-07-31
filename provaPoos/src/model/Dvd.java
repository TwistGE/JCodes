package model;

public class Dvd extends Produto{
    private String diretor;


    @Override
    void calcularPrecoVenda() {

    }
    public void calcularPrecoVenda(double cotacao) {
        setPrecoVenda(getPrecoVenda()*cotacao);
    }


}
