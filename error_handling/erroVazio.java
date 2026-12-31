import java.util.Scanner;

public class erroVazio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        // se caso não digitar nada
        if (nome.isBlank()) {          // vazio ou só espaços
            System.out.println("Você não digitou nada!");
        } else {
            System.out.println("Olá, " + nome);
        }
    }
}