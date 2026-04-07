import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double peso;
        double altura;
        double imc;

        System.out.println("Ingrese el peso:");
        peso = sc.nextDouble();

        System.out.println("Ingrese la altura:");
        altura = sc.nextDouble();

        imc = peso / (altura * altura);

        System.out.println("Tu IMC es: " + imc);

        if (imc < 18.5) {
            System.out.println("Bajo peso");
        } else if (imc >= 18.5 && imc <= 24.9) {
            System.out.println("Normal");
        } else if (imc >= 25 && imc <= 29.9) {
            System.out.println("Sobrepeso");
        } else {
            System.out.println("Obesidad");
        }
    }
}