// return sua sintax é semelhante a principal diferença que os valores podem ser utilizados novamente

public class return {
    static int somar(int a, int b) { // aqui tambem ele não usa void e sim o tipo dos parametros no caso int
        return a + b; // aqui esta a principal diferença 
    }

    static String saudar(String nome) {
        return "ola " + nome; 
    }

    public static void main(String[] args) {
        int resultado = somar(1, 2)
        
        System.out.println(resultado * 10);

        String msg = saudar("sam");
        System.out.println(msg.toUpperCase()); 
        
    }
}