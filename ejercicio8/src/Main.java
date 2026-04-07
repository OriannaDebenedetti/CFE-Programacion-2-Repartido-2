import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int cantnum;
        int suma;
        int contador;
        int ingreso;

        System.out.println("¿Cuántos números querés sumar?");
        cantnum = sc.nextInt();

        suma = 0;
        contador = 0;

        while (contador < cantnum) {
            System.out.println("Número " + (contador + 1) + ":");
            ingreso = sc.nextInt();
            suma = suma + ingreso;
            contador = contador + 1;
        }

        System.out.println("La suma total es: " + suma);
    }
}