public class operators {
    public static void main(String[] args) {
                int a = 7, b = 2;

        // aritméticos
        System.out.println(a + b);          // 9
        System.out.println(a - b);          // 5
        System.out.println(a * b);          // 14
        System.out.println(a / b);          // 3 (divisão inteira)
        System.out.println((double) a / b); // 3.5
        System.out.println(a % b);          // 1
        System.out.println(Math.pow(a, b)); // 49.0 (não existe **)

        // atribuição e incremento
        a += 3;                             // 10 (também -= *= /= %=)
        a++;                                // 11
        a--;                                // 10

        // comparação: == != > < >= <=
        System.out.println(a > b);          // true

        // lógicos: && || !
        System.out.println(a > 5 && b > 5); // false
        System.out.println(a > 5 || b > 5); // true
        System.out.println(!(a > 5));       // false

        // ternário
        String r = (a % 2 == 0) ? "par" : "ímpar"; // "par"
    }
}