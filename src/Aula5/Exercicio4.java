package Aula5;

import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite Valor das vendas de um Funcionário: ");
        double valorVendas = scanner.nextDouble();

        if (valorVendas < 1000) {
            double desconto =  valorVendas * 0.05;
            System.out.println("Desconto aplicado de 5%! "+desconto);
        }
        else if (valorVendas < 5000) {
            double desconto =  valorVendas * 0.10;
            System.out.println("Desconto aplicado de 10%! "+desconto);
        }
        else if (valorVendas > 5001) {
            double desconto = valorVendas * 0.15;
            System.out.println("Desconto aplicado de 15%! " + desconto);
            scanner.close();
        }
    }
}
