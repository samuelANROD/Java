// arquivo: ErroTipo.java
import java.util.InputMismatchException;
import java.util.Scanner;

public class erroTipo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // usando try catch caso digitar algo que não devia
        try {
            System.out.print("Idade: ");
            int idade = sc.nextInt();
            System.out.println("Idade: " + idade);

        } catch (InputMismatchException e) {
            System.out.println("Digite um número inteiro!");
        }
    }
}