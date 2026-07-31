package model;

import java.util.ArrayList;
import java.util.Scanner;

public class GerenciarCatalogo {
    public static void main(String[] args) {


        ArrayList<ContaCliente> clientes = new ArrayList<>();
        ContaCliente cliente1 = new ContaCliente();
        ContaCliente cliente2 = new ContaCliente();
        ContaCliente cliente3 = new ContaCliente();
        clientes.add(cliente1);
        clientes.add(cliente2);
        clientes.add(cliente3);

        Scanner sc = new Scanner(System.in);
        try {
            for (ContaCliente cl : clientes) {
                cl.setIdConta(Integer.parseInt(sc.nextLine()));
                cl.setNomeTitular(sc.nextLine());
                cl.setEmail(sc.nextLine());
            }
        }
            catch(Exception e){
                System.out.println(e.getMessage());
            }

        for(ContaCliente cl : clientes){
            System.out.println(" |"+ cl.getIdConta());
        }

        clientes.remove(2);

        System.out.println("Cliente removido!");
        for(ContaCliente cl : clientes){
            System.out.println("ID: "+ cl.getIdConta());
            System.out.println("Nome: "+ cl.getNomeTitular());
            System.out.println("Email "+ cl.getEmail());
            System.out.println("=========================");
        }

        System.out.println(clientes.size());


        for(ContaCliente cl : clientes){
            if (cl.equals(cl)) System.out.println("AAAAAAAAAAAAAAAAAAAAAAAAAACHEEEEI");
            break;
        }
    }


    }
