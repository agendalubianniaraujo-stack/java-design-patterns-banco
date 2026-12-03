
public class BancoFacade {

    private final Banco banco = Banco.getInstancia();

    public void depositar(double valor) {
        Operacao operacao = new Deposito();
        operacao.executar(valor);
    }

    public void sacar(double valor) {
        Operacao operacao = new Saque();
        operacao.executar(valor);
    }

    public double consultarSaldo() {
        return banco.getSaldo();
    }
}
