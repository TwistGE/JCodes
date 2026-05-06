import java.util.InputMismatchException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Teste {
    public static void main(String[] args) {
        while(true){
            try{

                int a, b, result;
                Scanner sc = new Scanner(System.in);

                System.out.println("Digite valor para A: ");
                a = Integer.parseInt(sc.nextLine());
                System.out.println("Digite valor para B:");
                b = sc.nextInt();
                result = a/b;

                System.out.println("Resultado: "+ result);
                break;

            }catch (NumberFormatException | InputMismatchException ex){
                System.out.println("Erro na entrada, valor deve ser inteiro!");
            }catch (ArithmeticException ex){
                System.out.println("Erro de divisão por Zero");
            }
        }
    }
}