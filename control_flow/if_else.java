public class if_else {
    public static void main(String[] args) {
        // numérico: usa == != > < >= <=
        int nota = 7;

        if (nota >= 9) {
            System.out.println("Ótimo");
        } else if (nota >= 6) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");
        }
        // Aprovado

        // String: usa .equals()
        String astro = "Sol";

        if (astro.equals("Sol")) {
            System.out.println("Estrela");
        } else if (astro.equals("Lua")) {
            System.out.println("Satélite");
        } else {
            System.out.println("Não sei");
        }
        // Estrela
    }
}