public class array {
    public static void main(String[] args) {
        int[] notas = {7, 9, 5};
        notas[0] = 8;                      // troca o primeiro

        for (int i = 0; i < notas.length; i++) { // diferente mas igual ao C/C++
            System.out.println(i + ": " + notas[i]);
        }
        // 0: 8
        // 1: 9
        // 2: 5

        // String
        String[] planetas = {"Terra", "Marte", "Vênus"};

        for (int i = 0; i < planetas.length; i++) {
            System.out.println(i + ": " + planetas[i]);
        }
        // 0: Terra
        // 1: Marte
        // 2: Vênus

        // for-each: quando não precisa do índice
        for (String p : planetas) {
            System.out.println(p);
        }

        // criar vazio, só com o tamanho
        int[] n = new int[3];              // {0, 0, 0}
        String[] s = new String[3];        // {null, null, null}
    }
}