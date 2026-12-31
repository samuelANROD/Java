public class erroDivision {
    public static void main(String[] args) {
        int a = 10, b = 0;

        try {
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("Erro: " + e.getMessage());  // Erro: / by zero
        }
        System.out.println(10.0 / 0);  // Infinity (double não dá erro)
    }
}