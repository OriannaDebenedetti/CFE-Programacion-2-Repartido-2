import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int numero = sc.nextInt();
        if (numero < 0) {
            System.out.println(" es negativo ");
        } else if (numero > 0) {
            System.out.println(" es positivo ");
        } else {
            System.out.println(" es cero ");
        }
    }
}