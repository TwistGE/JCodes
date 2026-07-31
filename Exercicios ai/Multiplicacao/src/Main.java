import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Informe um numero");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        for (int i = 1; i<=10; i++){
            System.out.printf(number + " X %d = %d\n", i, number*i);
        }
    }
}
