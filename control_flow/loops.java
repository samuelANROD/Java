import java.util.Scanner;

public class loops {
    public static void main(String[] args) {
        // for: tudo em uma linha
        for (int i = 0; i < 3; i++) {
            System.out.println(i);
        }
        // 0 1 2 (um por linha)

        // while: a mesma coisa, separada
        int i = 0;               // início
        while (i < 3) {          // condição
            System.out.println(i);
            i++;                 // passo (se esquecer, loop infinito)
        }
        // 0 1 2 (um por linha)

        // while com String: repete até digitar "sair"
        Scanner sc = new Scanner(System.in);
        String texto = "";
        while (!texto.equals("sair")) {
            System.out.print("Digite algo: (se quiser sair digite 'sair')");
            texto = sc.nextLine();
        }

        // do-while: executa pelo menos uma vez
        int n = 10;
        do {
            System.out.println(n);
            n++;
        } while (n < 3);         // tem ; no final
        // 10

        sc.close();
    }
}