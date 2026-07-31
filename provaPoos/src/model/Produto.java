package model;

public abstract class Produto {
    private String descricao;
    private double precoCusto;
    private double precoVenda;
    private int estoqueDisponivel;

    abstract void calcularPrecoVenda();

    public void vender (int qtd) throws EstoqueInsuficienteException{
        if (qtd > getEstoqueDisponivel()) throw new EstoqueInsuficienteException("Estoque Insuficiente!");
        estoqueDisponivel-=qtd;
    };

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPrecoCusto() {
        return precoCusto;
    }

    public void setPrecoCusto(double precoCusto) {
        this.precoCusto = precoCusto;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public double getEstoqueDisponivel() {
        return estoqueDisponivel;
    }

    public void setEstoqueDisponivel(int estoqueDisponivel) {
        this.estoqueDisponivel = estoqueDisponivel;
    }


}
