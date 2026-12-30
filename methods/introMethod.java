public class introMethod {

    // sem retorno (void), sem parâmetro
    static void saudar() {
        System.out.println("Olá!");
    }

    // sem retorno, com parâmetro String
    static void saudarNome(String nome) {
        System.out.println("Olá, " + nome);
    }

    // retorna número
    static int somar(int a, int b) {
        return a + b;
    }

    // retorna String
    static String juntar(String a, String b) {
        return a + " " + b;
    }

    public static void main(String[] args) {
        saudar();                             // Olá!
        saudarNome("Samuel");                 // Olá, Samuel

        int total = somar(2, 3);
        System.out.println(total);            // 5

        String texto = juntar("Via", "Lactea");
        System.out.println(texto);            // Via Lactea
    }
}