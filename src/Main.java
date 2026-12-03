
public class Main {

    public static void main(String[] args) {

        BancoFacade banco = new BancoFacade();

        System.out.println("=== SISTEMA BANCARIO ===");

        try {
            banco.depositar(1000.00);
            System.out.println("Deposito realizado: R$ 1000,00");

            banco.sacar(250.00);
            System.out.println("Saque realizado: R$ 250,00");

            System.out.printf("Saldo atual: R$ %.2f%n",
                    banco.consultarSaldo());

            banco.sacar(2000.00);

        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        System.out.println("=== OPERACAO FINALIZADA ===");
    }
}
