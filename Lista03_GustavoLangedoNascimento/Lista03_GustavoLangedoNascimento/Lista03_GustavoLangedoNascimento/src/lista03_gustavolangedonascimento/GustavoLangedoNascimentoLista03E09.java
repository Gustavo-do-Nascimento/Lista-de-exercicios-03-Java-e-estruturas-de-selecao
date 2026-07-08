package Lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E09 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        double medida01, medida02, medida03;
                 
        System.out.println("Digite a medida do primeiro lado: \n");
        medida01 = scanner.nextDouble();
        
        System.out.println("Digite a medida do segundo lado: \n");
        medida02 = scanner.nextDouble();
        
        System.out.println("Digite a medida do terceiro lado: \n");
        medida03 = scanner.nextDouble();
        
        
        if (medida01 > (medida02 + medida03) || medida02 > (medida01 + medida03) || medida03 > (medida01 + medida02)) {
        
            System.out.println("Não é um triângulo.\nFaça novamente.");
            
        } else {
               
        if (medida01==medida02 & medida02==medida03) {
            System.out.println("Triângulo Equilátero.");

        } else if (medida01 == medida02 || medida02 == medida03|| medida01 == medida03) {
            System.out.println("Triângulo Isósceles."); 

        } else {
            System.out.println("Triângulo Escaleno.");
        }            
        }
    } 
}