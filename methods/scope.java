public class scope {
    // escopo de classe: todos os methods enxergam
    static int contador = 0;
    static String nome = "classe";

    static void incrementar() {
        int passo = 1;           // escopo de method: só existe aqui
        contador += passo;
    }

    static void mostrarNome() {
        String nome = "method";  // esconde a da classe (shadowing)
        System.out.println(nome);
        System.out.println(Escopo.nome);
    }

    public static void main(String[] args) {
        incrementar();
        incrementar();
        System.out.println(contador);   // 2
        // System.out.println(passo);   // erro: passo é de incrementar()

        mostrarNome();                  // method
                                        // classe

        for (int i = 0; i < 3; i++) {   // escopo de bloco
            String texto = "volta " + i;
            System.out.println(texto);  // volta 0, volta 1, volta 2
        }
        // System.out.println(i);       // erro: i só existe no for
        // System.out.println(texto);   // erro: texto também
    }
}