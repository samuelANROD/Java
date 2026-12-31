class Foguete {
    String nome;
    double combustivel;
    static int total = 0;

    // method de objeto: usa os atributos de quem chamou
    void abastecer(double combustivel) {
        this.combustivel += combustivel;   // this = o objeto que chamou
    }

    // com retorno
    String status() {
        return nome + ": " + combustivel;
    }

    // recebe outro objeto e altera ele
    void transferir(Foguete outro, double qtd) {
        this.combustivel -= qtd;
        outro.combustivel += qtd;
    }

    // devolve o próprio objeto: permite encadear
    Foguete renomear(String nome) {
        this.nome = nome;
        return this;
    }

    // static: é da classe, não tem this
    static void registrar() {
        total++;
        // nome = "x";   // erro: static não enxerga atributo de objeto
    }
}

public class methods {
    public static void main(String[] args) {
        Foguete a = new Foguete();
        Foguete b = new Foguete();

        a.renomear("Apollo").abastecer(100);   // encadeado
        b.renomear("Ariane");

        a.transferir(b, 30);
        System.out.println(a.status());   // Apollo: 70.0
        System.out.println(b.status());   // Ariane: 30.0

        Foguete.registrar();              // chamado pela classe
        System.out.println(Foguete.total);   // 1
    }
}

// this é uma referência ao objeto atual, ou seja, à própria instância da classe