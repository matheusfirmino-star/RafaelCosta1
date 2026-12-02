package aula07;

public class Exercicio1 {
    static void main(String[] args) {

        int[] numeros = {10,20,30,40,50};
        int soma = 0;
        for (int i = 0; i < numeros.length; i++){
            soma +=  numeros[i];
        }
        System.out.println(soma);


    }
}
