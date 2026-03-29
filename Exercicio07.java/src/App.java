// Nome: Gabriel Ramos da Silva
// Matrícula: 1252211621112

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        int nota;

        Scanner teclado = new Scanner(System.in);

        System.out.println("\nValidação de Nota com Conceito");

        System.out.print("\nDigite a nota (0 a 100): ");
        nota = teclado.nextInt();

        while (nota < 0 || nota > 100) {
            System.out.println("\nNota inválida. Tente novamente.");
            System.out.print("\nDigite a nota (0 a 100): ");
            nota = teclado.nextInt();
        }
        if (nota >= 90) {
            System.out.println("\nConceito: A");
        } else if (nota >= 75) {
            System.out.println("\nConceito: B");
        } else if (nota >= 60) {
            System.out.println("\nConceito: C");
        } else {
            System.out.println("\nConceito: D");
        }
        teclado.close();
    }
}