import java.util.Arrays;
import java.util.List;

public class IteracaoNumerica {
    public static void main (String[] args){
        List<String> valores = Arrays.asList("1","5","2","3","4");
        final int maior = valores.stream().map(item -> Integer.parseInt(item)).reduce(0,(a,b) -> a > b ? a : b);
        System.out.println(maior);
    }
}
