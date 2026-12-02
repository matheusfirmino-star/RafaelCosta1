package Aula8;

import java.util.Scanner;

public class Exercicio6 {
    static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Número é impar ou par?: ");
        verificarPar(sc.nextInt());
    }
    static boolean verificarPar(int n){
        if(n%2==0){
            System.out.println("Par");
            return true;
        } else {
            System.out.println("Impar");
            return false;
        }
    }
}
