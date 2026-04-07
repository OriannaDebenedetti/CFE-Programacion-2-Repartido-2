import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("Ingrese un número entre 0 y 999:");
        numero = sc.nextInt();

        if (numero >= 0 && numero <= 9) {
            System.out.println("Tiene 1 cifra");
        } else if (numero >= 10 && numero <= 99) {
            System.out.println("Tiene 2 cifras");
        } else if (numero >= 100 && numero <= 999) {
            System.out.println("Tiene 3 cifras");
        }
    }
}