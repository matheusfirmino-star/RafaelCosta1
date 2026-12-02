package Aula8;

import java.util.Scanner;

public class Exercicio3 {
    public static int dobrar(int a) {
        return a + a;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um número que ele vai dobrar: ");
        int a = sc.nextInt();

        System.out.println("=====RESULTADO=====");
        System.out.println(dobrar(a));

        sc.close();
    }
}

