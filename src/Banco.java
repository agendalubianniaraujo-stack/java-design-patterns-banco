
public class Banco {

    private static final Banco instancia = new Banco();

    private double saldo = 0.0;

    private Banco() {
    }

    public static Banco getInstancia() {
        return instancia;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("Valor invalido");
        }

        saldo += valor;
    }

    public void sacar(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("Valor invalido");
        }

        if (valor > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        saldo -= valor;
    }
}
