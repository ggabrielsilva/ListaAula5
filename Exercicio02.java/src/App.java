// Nome: Gabriel Ramos da Silva
// Matrícula: 1252211621112

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.println("\nClassificação de Triângulo\n ");

        System.out.print("Lado A: ");
        int ladoA = teclado.nextInt();

        System.out.print("Lado B: ");
        int ladoB = teclado.nextInt();

        System.out.print("Lado C: ");
        int ladoC = teclado.nextInt();

        if (ladoA == ladoB && ladoB == ladoC) {
            System.out.println("\nEquilátero");
        } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
            System.out.println("\nIsósceles");
        } else
            System.out.println("\nEscaleno");

        teclado.close();
    }
}
