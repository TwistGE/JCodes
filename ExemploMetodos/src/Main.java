import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List lista = new ArrayList<>();
        lista.add("Fatec");
        lista.add(12.50);
        lista.add(System.currentTimeMillis());
        lista.add("Fatec");
        lista.add("Fatec");
        lista.add("Fatec");
        lista.add(2);


        //Imrpimir a qtd de elemntos

        System.out.println("Total de elementos: " +lista.size());
        System.out.println("em fatec na Lista: ");
        System.out.println(lista.contains("Fatec"));

        while (lista.contains("Fatec")) lista.remove("Fatec");
        System.out.println("Total de elementos: " +lista.size());


        for (Object o : lista){
            System.out.println(o);
        }
    }
}