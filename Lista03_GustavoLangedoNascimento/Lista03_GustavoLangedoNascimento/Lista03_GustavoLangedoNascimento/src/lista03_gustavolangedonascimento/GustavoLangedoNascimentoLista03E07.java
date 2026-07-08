package Lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E07 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int numero, numero02;
        
        System.out.println("Digite um número: \n");
        numero = scanner.nextInt();
        
        System.out.println("Digite outro número: \n");
        numero02 = scanner.nextInt();
        
        if (numero % numero02 == 0) {
            System.out.println("O primeiro número digitado é múltiplo do segundo");
            
        } else {
            System.out.println("O primeiro número digitado não é múltiplo do segundo");
        }
    } 
}
