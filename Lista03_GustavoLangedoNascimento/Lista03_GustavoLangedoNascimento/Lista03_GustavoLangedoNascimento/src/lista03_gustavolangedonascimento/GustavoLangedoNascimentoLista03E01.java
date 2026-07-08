package lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E01 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        double largura, comprimento, area;
        
        System.out.println("Digite a largura da sala(em metros): \n");
        largura = scanner.nextDouble();
        
        System.out.println("Digite o comprimento da sala(em metros): \n");
        comprimento = scanner.nextDouble();
 
        area = largura*comprimento;
        
        System.out.println("A área da sala é "+area+"m");
    } 
}
