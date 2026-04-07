import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int numero = sc.nextInt();

        if (numero % 2 == 0) {
            System.out.println("es par");
        } else if (numero % 2 != 0) {
            System.out.println("es impar");
        }
    }
}