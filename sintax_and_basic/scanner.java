import java.util.Scanner;

public class scanner {
    public static void main(String[] args) {
        // abrir um scanner tipo abrir um input
        Scanner sc = new Scanner(System.in);

        System.out.println("name: ");
        string name = sc.next();
        sc.nextLine(); // limpa o enter que sobrou
        // nextInt(); , nextDouble(); ... 

        System.out.println("seu nome: " + name);

        sc.close(); // fecha o scanner boa pratica
    }
}