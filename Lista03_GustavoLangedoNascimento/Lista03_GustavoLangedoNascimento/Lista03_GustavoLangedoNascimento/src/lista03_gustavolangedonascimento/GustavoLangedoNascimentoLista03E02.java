package lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E02 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int vasilhameP, vasilhameG;
        double conta;
        
        System.out.println("Quantos vasilhames de 1 Litro ou menos foram reciclados: \n");
        vasilhameP = scanner.nextInt();
        
        System.out.println("Quantos vasilhames de maiores de 1 Litro foram reciclados: \n");
        vasilhameG = scanner.nextInt();
       
        conta = (vasilhameP * 0.10) + (vasilhameG * 0.25);
        
        System.out.println("O crédito obtido com a reciclagem foi de R$"+ conta);
    } 
}
