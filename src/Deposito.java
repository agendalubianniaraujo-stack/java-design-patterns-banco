
public class Deposito implements Operacao {

    @Override
    public void executar(double valor) {
        Banco.getInstancia().depositar(valor);
    }
}
