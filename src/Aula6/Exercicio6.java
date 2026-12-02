package Aula6;
import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos números da sequência de Fibonacci deseja exibir?: ");
        int quantidade = sc.nextInt();

        int a = 0;
        int b = 1;
        int contador = 1;

        System.out.println("Sequência de Fibonacci:");

        while (contador <= quantidade) {
            System.out.print(a + " ");

            int proximo = a + b;
            a = b;
            b = proximo;

            contador++;
        }

        sc.close();
    }
}