package Aula6;

public class Exercicio3 {
    public static void main(String[] args) {
        int positivo = 5;
        long fatorial = 1;
        int i =1;
        do{
            fatorial *= i;
            i++;
        } while (i <= positivo);
        System.out.println("O Número é: "+positivo+ "! O Fatorial é: "+fatorial);
    }
}
