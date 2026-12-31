class Planeta {
    // atributos
    String nome;
    double massa;
    int luas = 0;

    static String sistema = "sistema solar";
}

public class introOOP2 {
    public static void main(String[] args) {
        
        // obj 1
        Planeta p1 = new Planeta(); // criando um objeto
        System.out.println(p1.nome);
        System.out.println(p1.massa);

        p1.nome = "terra";
        p1.massa = 1.0;
        p1.luas = 1;

        // obj 2
        Planeta p2 = new Planeta();
        p2.nome = "marte";
        p2.massa = 0.107;
        p2.luas = 2;

        System.out.println(p1.nome + ": " + p1.luas);
        System.out.println(p2.nome + ": " + p2.luas);

        // basicamente isso bem semelhante ao c++ na criação só muda sintax

    }
}