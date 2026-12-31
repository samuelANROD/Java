class Conta {
    public String dono;         // qualquer classe
    protected String agencia;   // mesmo pacote + subclasses
    int numero;                 // sem nada: só o mesmo pacote
    private double saldo;       // só dentro de Conta

    public void depositar(double valor) {
        if (valido(valor)) {
            saldo += valor;
        }
    }

    public double getSaldo() {
        return saldo;
    }

    // method private: uso interno da classe
    private boolean valido(double valor) {
        return valor > 0;
    }
}

public class permisson {
    public static void main(String[] args) {
        Conta c = new Conta();
        c.dono = "Samuel";                  // ok: public
        c.depositar(50);
        c.depositar(-10);                   // ignorado
        System.out.println(c.dono);         // Samuel
        System.out.println(c.getSaldo());   // 50.0

        // c.saldo = 999;    // erro: saldo é private
        // c.valido(10);     // erro: valido é private
    }
}