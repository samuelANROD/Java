import java.util.Scanner;

public class input_vetor {
    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        // 1. array numérico
        int[] notas = new int[3];
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + i + ": ");
            notas[i] = sc.nextInt();
        }
        sc.nextLine();   // limpa o Enter antes de ler String

        // 2. array de String
        String[] planetas = new String[3];
        for (int i = 0; i < planetas.length; i++) {
            System.out.print("Planeta " + i + ": ");
            planetas[i] = sc.nextLine();
        }

        // ==============================================================

        // 3. matriz numérica (2 linhas, 2 colunas)
        int[][] m = new int[2][2];
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print("m[" + i + "][" + j + "]: ");
                m[i][j] = sc.nextInt();
            }
        }
        sc.nextLine();   // limpa o Enter de novo

        // 4. matriz de String (2 linhas, 2 colunas)
        String[][] astros = new String[2][2];
        for (int i = 0; i < astros.length; i++) {
            for (int j = 0; j < astros[i].length; j++) {
                System.out.print("astros[" + i + "][" + j + "]: ");
                astros[i][j] = sc.nextLine();
            }
        }

        // ================================================================

        // mostrar os arrays
        for (int n : notas) {
            System.out.print(n + " ");
        }
        System.out.println();

        for (String p : planetas) {
            System.out.print(p + " ");
        }
        System.out.println();

        // mostrar as matrizes
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < astros.length; i++) {
            for (int j = 0; j < astros[i].length; j++) {
                System.out.print(astros[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}