class Estrela {
    // atributos: os dados de cada objeto
    private String nome;
    private double massa;

    // construtor: roda quando se usa new
    public Estrela(String nome, double massa) {
        this.nome = nome;
        this.massa = massa;
    }

    // getters: leem os atributos
    public String getNome() {
        return nome;
    }

    public double getMassa() {
        return massa;
    }

    // setter: altera com controle
    public void setMassa(double massa) {
        if (massa > 0) {
            this.massa = massa;
        }
    }

    // method do objeto
    public void mostrar() {
        System.out.println(nome + ": " + massa + " massas solares");
    }
}

public class introOOP {
    public static void main(String[] args) {
        Estrela a = new Estrela("Sol", 1.0);
        Estrela b = new Estrela("Sirius A", 2.06);

        a.mostrar();                       // Sol: 1.0 massas solares
        b.mostrar();                       // Sirius A: 2.06 massas solares

        a.setMassa(-5);                    // ignorado pelo setter
        System.out.println(a.getMassa());  // 1.0
        // a.massa = -5;                   // erro: massa é private
    }
}