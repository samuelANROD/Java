public class parameters {
    // sem parâmetro
    static void linha() {
        System.out.println("-----");
    }

    // numéricos
    static double media(double a, double b) {
        return (a + b) / 2;
    }

    // String + int
    static String repetir(String texto, int vezes) {
        String r = "";
        for (int i = 0; i < vezes; i++) {
            r += texto;
        }
        return r;
    }

    // tenta mudar o parâmetro
    static void dobrar(int n) {
        n = n * 2;
    }

    public static void main(String[] args) {
        linha();                                // -----
        System.out.println(media(7.0, 9.0));    // 8.0
        System.out.println(repetir("ab", 3));   // ababab

        int x = 5;
        dobrar(x);
        System.out.println(x);                  // 5 (não mudou)
    }
}