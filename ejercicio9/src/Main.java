
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        String contraseña;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Ingresa tu contraseña:");
            contraseña = sc.nextLine();

            if (!contraseña.equals("java123")) {
                System.out.println("Contraseña incorrecta.");
            }

        } while (!contraseña.equals("java123"));

        System.out.println("¡Acceso correcto!");
    }
}