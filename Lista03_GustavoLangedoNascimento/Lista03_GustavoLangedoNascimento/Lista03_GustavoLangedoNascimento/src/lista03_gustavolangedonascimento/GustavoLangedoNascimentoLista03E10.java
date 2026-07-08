package Lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E10 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int coluna, linha;

        do {

            System.out.print("Digite a coluna (1 a 8): ");
            coluna = scanner.nextInt();

            System.out.print("Digite a linha (1 a 8): ");
            linha = scanner.nextInt();

            if (coluna < 1 || coluna > 8 || linha < 1 || linha > 8) {
                System.out.println("Valor inválido!");
            }
        } while (coluna < 1 || coluna > 8 || linha < 1 || linha > 8);

        if ((coluna + linha) % 2 == 0) {
            System.out.println("A casa é preta.");

        } else {
            System.out.println("A casa é branca.");
        }
    }
}