package Aula5;

import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite nome do Funcionário: ");
        String nomeFuncionario = scanner.nextLine();

        System.out.println("Digite Quantidade de Horas Trabalhadas: ");
        double quantidadeHoras = scanner.nextInt();

        System.out.println("Digite Horas extras: ");
        double valorHora = scanner.nextInt();

        if (quantidadeHoras > 40) {
            double horasExtras = quantidadeHoras - 40;
            double valorHoraExtra = valorHora * 1.5; // 50% a mais que a hora normal
            double totalExtras = horasExtras * valorHoraExtra;

            System.out.printf(nomeFuncionario + " fez hora(s) extra(s).", horasExtras);
            System.out.printf("Valor a ser pago pelas horas extras: R$ %.2f%n", totalExtras);
        } else {
            System.out.println("O funcionário não fez horas extras.");
        }
        scanner.close();
    }
}
