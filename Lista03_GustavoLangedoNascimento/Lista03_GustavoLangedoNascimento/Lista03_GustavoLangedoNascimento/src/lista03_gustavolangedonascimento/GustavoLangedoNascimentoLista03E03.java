package Lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E03 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        int numero, centena, dezena, unidade, numeroInvertido;
        
        do {
       
        System.out.println("Digite um número de 3 algarismos: \n");
        numero = scanner.nextInt();
            
        } while (numero < 100 && numero > 999);
        
        centena = numero / 100;

        dezena = (numero % 100) / 10;

        unidade = numero % 10;

        numeroInvertido = unidade * 100 + dezena * 10 + centena;

        System.out.println("Número invertido: " + numeroInvertido); {
        
        }
    } 
}
