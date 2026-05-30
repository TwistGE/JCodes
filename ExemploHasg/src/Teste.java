import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Teste {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa(1, "Julia Silva");
        Pessoa p2 = new Pessoa(2, "Mariana Eloise");
        Pessoa p3 = new Pessoa(3, "Lemuel Bastos");
        //Pessoa p4 = new Pessoa(1, "Julia Silva Barbosa"); //pode criar objets diferntes com msmo dado.

        Set<Pessoa> conjunto = new HashSet<>(); //criando conjunto hash
        conjunto.add(p1);
        conjunto.add(p2);
        conjunto.add(p3);

        List<Pessoa> lista = new ArrayList<>(conjunto); //explique
        //conjunto.add(p4); //N vai ser add pq... nessa logica ele pega o idPessoa, e o hashCode. se for identico, ele nao coloca, mas se o hashCode for diferente vai add...


        System.out.println("Tamanho conjunto: " + conjunto.size());

        for (Pessoa p : conjunto){
            System.out.println(p);
        }

        //A logica do hashSet
        //todo objeto igual deve conter o mesmo hashCode


        Scanner sc = new Scanner(System.in);

        int codProc = Integer.parseInt(sc.nextLine());
        /*for (Pessoa p : conjunto){
            if (p.getIdPessoa() ==codProc){
                System.out.println("Tem pessoa Lista");
                break;
            }
        }*/
        //Explique, anote, quero entender certinho
        Pessoa pessoaProc = new Pessoa();
        System.out.println("Difite o id da Pessoa a procurar: ");
        pessoaProc.setIdPessoa(Integer.parseInt(sc.nextLine()));
        if(lista.contains(pessoaProc)) pessoaProc = lista.get(lista.indexOf(pessoaProc));
    }
}