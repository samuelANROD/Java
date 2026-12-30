// tipo void é um method que não retorna um valor ou seja
// ele só imprime sem permitir que vc mexa com resultado

public class void {
    static void somar(int a, int b) {
        System.out.println(a + b);
    }

    static void saudar(String nome) {
        System.out.println("ola mundo " + nome);
    }

    public static void main(String[] args) {
        somar(1, 2);
        saudar("sam");
    }
}