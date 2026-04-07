import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);}
        int numero1, numero2, numero3;

        System.out.println("Ingrese el primer número:");
        numero1 = sc.nextInt();

        System.out.println("Ingrese el segundo número:");
        numero2 = sc.nextInt();

        System.out.println("Ingrese el tercer número:");
        numero3 = sc.nextInt();

        if (numero1 > numero2 && numero1 > numero3) {
            System.out.println("El mayor es el primero");
        } else if (numero2 > numero1 && numero2 > numero3) {
            System.out.println("El mayor es el segundo");
        } else {
            System.out.println("El mayor es el tercero");
        }
    }
}