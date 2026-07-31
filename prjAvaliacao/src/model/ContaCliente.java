package model;

import java.util.Objects;

public class ContaCliente {
    private int idConta;
    private String nomeTitular;
    private String email;

    public int getIdConta() {
        return idConta;
    }

    public void setIdConta(int idConta) {
        this.idConta = idConta;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws sendAlert{
        if (email == null || email.length()<10){
            throw new sendAlert("Erro: o e-mail da conta de streaming deve possuir no minimo 10 caracteres");
        }
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ContaCliente cliente = (ContaCliente) o;
        return cliente.idConta==1;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(idConta);
    }



}
