package model;

import view.GerenciarAcesso;

public class Gerente extends Funcionario implements Logavel{
    @Override
    public void login() {
        System.out.println("Gerente entrou no sistema");
        GerenciarAcesso.logados.add(this);
    }

    @Override
    public void logout() {
        System.out.println("Secretaria saiu no sistema");
        GerenciarAcesso.logados.remove(this);
    }
}
