public class overloading {
    // muda o tipo
    static int somar(int a, int b) {
        return a + b;
    }

    static double somar(double a, double b) {
        return a + b;
    }

    // muda a quantidade
    static int somar(int a, int b, int c) {
        return a + b + c;
    }

    // String
    static String somar(String a, String b) {
        return a + b;
    }

    // simulando valor padrão
    static void saudar(String nome, String saudacao) {
        System.out.println(saudacao + ", " + nome);
    }

    static void saudar(String nome) {
        saudar(nome, "Olá");   // chama a versão de cima
    }

    public static void main(String[] args) {
        System.out.println(somar(2, 3));         // 5
        System.out.println(somar(2.5, 3.0));     // 5.5
        System.out.println(somar(1, 2, 3));      // 6
        System.out.println(somar("ab", "cd"));   // abcd
        System.out.println(somar(2, 3.5));       // 5.5 (o int vira double)

        saudar("Samuel");                        // Olá, Samuel
        saudar("Samuel", "Bom dia");             // Bom dia, Samuel
    }
}