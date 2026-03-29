// Nome: Gabriel Ramos da Silva
// Matrícula: 1252211621112

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);

        System.out.println("\nCalculadora com switch/case");

        System.out.print("\nDigite o primeiro número: ");
        double numero1 = teclado.nextDouble();

        System.out.print("\nDigite o segundo número: ");
        double numero2 = teclado.nextDouble();

        System.out.println("\nOperações: 1-Soma 2-Subtração 3-Multiplicação 4-Divisão");

        System.out.print("\nEscolha uma opção: ");
        int opcao = teclado.nextInt();

        switch (opcao) {
            case 1:
                System.out.println("Resultado: " + (numero1 + numero2));
                break;
            case 2:
                System.out.println("Resultado: " + (numero1 - numero2));
                break;
            case 3:
                System.out.println("Resultado: " + (numero1 * numero2));
                break;
            case 4:
                if (numero2 == 0) {
                    System.out.println("\nErro: divisão por zero não é permitida.");
                } else {
                    System.out.println("Resultado: " + (numero1 / numero2));
                }
                break;

            default:
                System.out.println("\nCodígo inválido!");
        }

        teclado.close();
    }
}
