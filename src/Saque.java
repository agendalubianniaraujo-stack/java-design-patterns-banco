
public class Saque implements Operacao {

    @Override
    public void executar(double valor) {
        Banco.getInstancia().sacar(valor);
    }
}
