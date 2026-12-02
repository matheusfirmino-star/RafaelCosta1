package Aula6;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite Nome de Aluno: ");
        String nome = sc.nextLine();

        System.out.println("Digite Nota de Aluno: ");
        double nota = sc.nextDouble();

        System.out.println("Digite Nota de Aluno: ");
        double nota2 = sc.nextDouble();

        System.out.println("Digite Nota de Aluno: ");
        double nota3 = sc.nextDouble();

        System.out.println("Digite Nota de Aluno: ");
        double nota4 = sc.nextDouble();

        System.out.println("Digite Nota de Aluno: ");
        double nota5 = sc.nextDouble();

        int media = (int)(nota+nota2+nota3+nota4/3);
        System.out.println("Média de "+nome+" é: "+media);
    }
}
