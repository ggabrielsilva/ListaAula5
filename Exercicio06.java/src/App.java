// Nome: Gabriel Ramos da Silva
// Matrícula: 1252211621112

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        int n;
        int multiplicador = 1;

        Scanner teclado = new Scanner(System.in);

        System.out.println("\nTabuada\n");
        System.out.print("Digite o número: ");
        n = teclado.nextInt();

        while (multiplicador <= 10) {

            int resultado = n * multiplicador;

            System.out.println(n + " x " + multiplicador + " = " + resultado);
            multiplicador++;
        }

        teclado.close();
    }
}