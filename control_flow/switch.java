public class switch {
    public static void main(String[] args) {
                int dia = 2;

        // switch comum
        switch (dia) {
            case 1:
                System.out.println("Domingo");
                break;
            case 2:
                System.out.println("Segunda");
                break;
            default:
                System.out.println("Outro dia");
        }
        // Segunda

        // String (aqui não precisa de .equals)
        String cor = "azul";

        switch (cor) {
            case "vermelho":
                System.out.println("Estrela fria");
                break;
            case "azul":
                System.out.println("Estrela quente");
                break;
            default:
                System.out.println("Outra cor");
        }
        // Estrela quente

        // forma moderna (Java 14+): sem break
        switch (cor) {
            case "vermelho" -> System.out.println("Fria");
            case "azul", "branco" -> System.out.println("Quente");
            default -> System.out.println("Outra");
        }
        // Quente
    }
}