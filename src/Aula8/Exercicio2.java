package Aula8;

import java.util.Scanner;

public class Exercicio2 {
    public static int somar(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número: ");
        int a = sc.nextInt();

        System.out.println("Digite um número: ");
        int b = sc.nextInt();

        System.out.println("=====SOMA=====");
        System.out.println(somar(a, b));

        sc.close();
    }
}