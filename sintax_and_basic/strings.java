public class strings {
    public static void main(String[] args) {
                String s = "Via Lactea";

        // tamanho e acesso
        s.length();               // 10 (com parênteses)
        s.charAt(0);              // 'V' (não existe s[0])
        s.substring(4);           // "Lactea"
        s.substring(0, 3);        // "Via" (o fim não entra)

        // busca
        s.indexOf("L");           // 4 (-1 se não achar)
        s.contains("Lac");        // true
        s.startsWith("Via");      // true
        s.endsWith("a");          // true

        // transformar (sempre devolve uma String nova)
        s.toUpperCase();          // "VIA LACTEA"
        s.toLowerCase();          // "via lactea"
        s.replace("a", "o");      // "Vio Locteo"
        "  oi  ".trim();          // "oi"
        "ab".repeat(3);           // "ababab" (Java 11+)

        // comparar
        String x = "sol";
        String y = new String("sol");
        x == y;                   // false (compara a referência)
        x.equals(y);              // true  (compara o texto)
        x.equalsIgnoreCase("SOL"); // true
        "a".compareTo("b");       // -1 (negativo = vem antes)

        // vazia
        "".isEmpty();             // true
        "  ".isBlank();           // true (Java 11+)

        // separar e juntar
        String[] p = "sol,lua,marte".split(","); // p[0] é "sol"
        String.join("-", p);      // "sol-lua-marte"

        // converter
        int n = Integer.parseInt("42");
        double d = Double.parseDouble("3.14");
        String t = String.valueOf(42);            // "42"

        // formatar
        String f = String.format("%s: %d", "Luas", 2); // "Luas: 2"

        // texto em várias linhas (Java 15+)
        String bloco = """
            linha 1
            linha 2
            """;

        // montar texto aos poucos, ex.: em loop
        StringBuilder sb = new StringBuilder();
        sb.append("Olá").append(" mundo");
        sb.reverse();             // "odnum álO"
        String fim = sb.toString();
    }
}