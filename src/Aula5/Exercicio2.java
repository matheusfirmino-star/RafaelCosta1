package Aula5;

import java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite Produto: ");
        String produto = scanner.nextLine();

        System.out.println("Digite Valor do Produto: ");
        double valor = scanner.nextDouble();
        System.out.println(produto);
        if (valor > 100) {
            double desconto =  valor * 0.10;
            System.out.println("Desconto aplicado! Compra maior que 100R$! "+desconto);
        } else {
            System.out.println("Sem desconto pra comédia!");

            scanner.close();
        }
    }
}
