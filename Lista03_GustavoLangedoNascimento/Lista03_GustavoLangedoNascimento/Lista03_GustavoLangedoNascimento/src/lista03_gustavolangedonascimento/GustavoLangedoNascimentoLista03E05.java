package Lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E05 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int numero;
        
        System.out.println("Digite um número: \n");
        numero = scanner.nextInt();
        
        if (numero % 2 == 0) {
            System.out.println("O número digitado é par");
            
        } else {
            System.out.println("O número digitado é ímpar");
        }
    } 
}