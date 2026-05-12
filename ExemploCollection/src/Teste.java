import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Teste {
    public static void main(String[] args) {
        List lista = new LinkedList(); //Lista de qlqr coisa

        //Simular tempo
        long inicio, fim;
        double tempo;

        //adicionar 2600000 valores em uma lista
        inicio = System.currentTimeMillis();
        for (int i =0; i<2600000; i++){
            lista.add(i);
        }
        
        fim = System.currentTimeMillis();

        tempo = (fim-inicio) /1000.0;
        System.out.println("Tempo para inserção em segundos: "+tempo);

        //percorrer os 2600000 da lista
        inicio = System.currentTimeMillis();
        for (Object o: lista){
            int x = (int) o;
        }
        fim = System.currentTimeMillis();
        tempo = (fim-inicio) /1000.0;
        System.out.println("Tempo para Varredura em segundos: "+tempo);
    }
}