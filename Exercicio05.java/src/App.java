// Nome: Gabriel Ramos da Silva
// Matrícula: 1252211621112

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        int num;
        int soma = 0;

        Scanner teclado = new Scanner(System.in);

        System.out.println("\nSoma até Digitar Zero");
        System.out.print("\nDigite um número (0 para encerrar):");
        num = teclado.nextInt();

        while (num != 0) {
            soma = soma + num;

            System.out.print("\nDigite um número (0 para encerrar):");
            num = teclado.nextInt();
        }

        System.out.println("\nSoma total: " + soma);

        teclado.close();
    }
}
