package Aula5;

import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite id de Produto: ");
        int idProduto = scanner.nextInt();

        switch (idProduto){
            case 1:
                System.out.println("1- Eletrônicos");
                break;
                case 2:
                    System.out.println("2- Alimentos");
                    break;
                    case 3:
                        System.out.println("3- Vestuário");
                        break;
            default:
                System.out.println("Codigo inválido! Digite novamente de 1 a 3!");
        }
    }
}

