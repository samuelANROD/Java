public class matriz {
    public static void main(String[] args) {
                // numérica: 2 linhas, 3 colunas
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6}
        };
        System.out.println(m[1][2]);       // 6 (linha 1, coluna 2)

        for (int i = 0; i < m.length; i++) {            // linhas
            for (int j = 0; j < m[i].length; j++) {     // colunas
                System.out.print(m[i][j] + " ");
            }
            System.out.println();          // pula a linha
        }
        // 1 2 3
        // 4 5 6

        // String: 2 linhas, 2 colunas
        String[][] astros = {
            {"Sol", "Estrela"},
            {"Lua", "Satélite"}
        };

        for (int i = 0; i < astros.length; i++) {
            for (int j = 0; j < astros[i].length; j++) {
                System.out.print(astros[i][j] + " ");
            }
            System.out.println();
        }
        // Sol Estrela
        // Lua Satélite

        // criar vazia
        int[][] v = new int[2][3];         // tudo 0
        String[][] t = new String[2][3];   // tudo null
    }
}