package Aula8;

import java.util.Scanner;

public class Exercicio4 {
    public static double converterCelsiusParaFahrenheit(double celsius) {
        double F = celsius * 1.8 + 32;
        return F;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite um Celsius para Converte-lo para Fahrenheit: ");
        double celsius = converterCelsiusParaFahrenheit(sc.nextDouble());

        System.out.println("=====RESULTADO=====");
        System.out.println(celsius);

        sc.close();
    }
}
