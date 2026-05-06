package model;

import exception.CaixaException;

/**
 * Modelo que representa uma conta caixa com operações financeiras básicas.
 * Mantém o saldo e valida as operações de depósito e saque.
 */
public class Caixa {

    /**
     * Saldo atual da conta. Inicializado em 0.0 por padrão.
     */
    private double saldo;

    /**
     * Realiza um depósito na conta.
     * O valor informado deve ser maior que zero para ser aceito.
     *
     * @param valor Valor a ser depositado. Deve ser positivo.
     * @throws CaixaException com código "RF01EX01" se o valor for menor ou igual a zero.
     */
    public void depositar(double valor) throws CaixaException {
        if (valor <= 0) {
            throw new CaixaException("RF01EX01");
        } else {
            saldo += valor;
        }
    }

    /**
     * Realiza um saque na conta.
     * O valor informado não pode ser maior que o saldo disponível.
     *
     * @param valor Valor a ser sacado. Deve ser menor ou igual ao saldo atual.
     * @throws CaixaException com código "RF01EX02" se o valor for maior que o saldo.
     */
    public void sacar(double valor) throws CaixaException {
        if (valor > saldo) {
            throw new CaixaException("RF01EX02");
        } else {
            saldo -= valor;
        }
    }

    /**
     * Retorna o saldo atual da conta.
     *
     * @return Saldo disponível como {@code double}.
     */
    public double getSaldo() {
        return saldo;
    }
}