// Nome: Gabriel Ramos da Silva
// Matrícula: 1252211621112

import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner teclado = new Scanner(System.in);

        System.out.println("\nContador de 1 a N");

        System.out.print("\nDigite N: ");
        int num = teclado.nextInt();

        if (num <= 0) {
            System.out.println("Valor inválido. N deve ser maior que zero.");
        } else {
            int contador = 1;

            while (contador <= num) {
                System.out.println(contador);
                contador++;
            }

            System.out.println("Contagem concluída");
        }
        teclado.close();
    }
}
