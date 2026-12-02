package Aula8;

import java.util.Scanner;

public class Exercicio7 {
    public static int maiorNumero(int n1, int n2, int n3) {
        int maior = 1;
        if (n1 > n2 && n1 > n3) {
            maior = n1;
        }
        if (n2 > maior) {
            maior = n2;
        }
        if (n3 > maior) {
            maior = n3;
        }
        return maior;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        int n1 = sc.nextInt();

        System.out.println("Digite o segundo numero: ");
        int n2 = sc.nextInt();

        System.out.println("Digite o terceiro numero: ");
        int n3 = sc.nextInt();

        int resultado = maiorNumero(n1, n2, n3);
        System.out.println("O Maior Numero é: " + resultado);
    }
}
