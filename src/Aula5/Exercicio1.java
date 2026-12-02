package Aula5;

import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Digite sua idade: ");
        int idade = scanner.nextInt();

        if (idade < 18) {
            System.out.println(nome + " Não pode entrar, Menor de idade! Idade: " + idade);
        } else {
            System.out.println("Acesso liberado para: "+nome+" !");

            scanner.close();
        }
    }
}
