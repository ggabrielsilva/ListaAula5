// Nome: Gabriel Ramos da Silva
// Matrícula: 1252211621112

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        int numero;

        Scanner teclado = new Scanner(System.in);

        System.out.print("\nDigite um número inteiro: ");
        numero = teclado.nextInt();

        if (numero % 2 == 0) {
            System.out.println("\nO Número " + numero + " é Par.");
        } else {
            System.out.println("\nO Número " + numero + " é Ímpar.");
        }

        teclado.close();
    }
}
