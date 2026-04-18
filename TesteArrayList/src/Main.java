import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ArrayList<Pessoa> lista = new ArrayList<>();

        lista.add(new Pessoa("Nava",    "Rua Tomate, 10",     "1111-1111"));
        lista.add(new Pessoa("Ana",     "Av. Paulista, 200",  "2222-2222"));
        lista.add(new Pessoa("Bruno",   "Rua das Flores, 5",  "3333-3333"));
        lista.add(new Pessoa("Carla",   "Alameda Santos, 99", "4444-4444"));
        lista.add(new Pessoa("Diego",   "Rua Augusta, 300",   "5555-5555"));

        for (Pessoa p : lista){
            System.out.println(p);
        }

        lista.forEach(pessoa -> {
            System.out.println(pessoa);
        });

    }
}