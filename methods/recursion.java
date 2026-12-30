public class recursion {
    // numérico
    static int fatorial(int n) {
        if (n <= 1) return 1;          // caso base
        return n * fatorial(n - 1);    // caso recursivo
    }

    // String
    static String inverter(String s) {
        if (s.isEmpty()) return "";    // caso base
        return inverter(s.substring(1)) + s.charAt(0);
    }

    // void
    static void contagem(int n) {
        if (n == 0) {
            System.out.println("Fim");
            return;                    // só encerra o method
        }
        System.out.println(n);
        contagem(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(fatorial(4));       // 24
        System.out.println(inverter("java"));  // avaj
        contagem(3);                           // 3, 2, 1, Fim (um por linha)
    }
}