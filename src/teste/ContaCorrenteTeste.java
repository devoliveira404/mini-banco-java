package teste;
import cliente.Cliente;
import conta.ContaCorrente;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ContaCorrenteTeste {
    private final Cliente cliente = new Cliente("Teste teste", "00000000000", "Rua 0 Bairro 1", LocalDate.now());
    private final ContaCorrente contaCorrente = new ContaCorrente(cliente.getNome(), cliente);

    public void testeGeral () {
        System.out.println(contaCorrente.extrato());
        contaCorrente.depositar(BigDecimal.valueOf(500));
        System.out.println(contaCorrente.extrato());
        contaCorrente.sacar(BigDecimal.valueOf(250));
        System.out.println(contaCorrente.extrato());
        contaCorrente.depositar(BigDecimal.valueOf(500));
        System.out.println(contaCorrente.extrato());
        System.out.println(contaCorrente);
    }

    @Override
    public String toString(){
       return "ContaCorrenteTeste {" +
               "titular= '" + contaCorrente.getTitular() +
               "', " +
               "saldo= " + contaCorrente.getSaldo() +
               "}";
    }

    public static void main (String[] args) {
        new ContaCorrenteTeste().testeGeral();
    }
}