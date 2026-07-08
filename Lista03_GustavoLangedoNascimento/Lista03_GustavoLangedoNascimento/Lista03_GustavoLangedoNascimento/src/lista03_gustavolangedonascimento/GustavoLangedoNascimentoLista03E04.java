package Lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E04 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int num, num2;
        
        System.out.println("Digite um número: \n");
        num = scanner.nextInt();
        
        System.out.println("Digite outro número: \n");
        num2 = scanner.nextInt();
        
        if (num > num2) {
            
            System.out.println("O número "+num+" é maior que o número "+num2);
            
        } else {
            
            System.out.println("O número "+num2+" é maior que o número "+num);
        }
    } 
}