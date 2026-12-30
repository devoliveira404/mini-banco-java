package conta;
import cliente.Cliente;
import jdk.jfr.ContentType;

import java.math.BigDecimal;

public class ContaCorrente extends Conta {
    private static long contador = 1000L;
    private final String numeroConta;

    public ContaCorrente (String titular, Cliente cliente) {
        super(titular, cliente);
        numeroConta = gerarNumeroConta();
    }

    private String gerarNumeroConta() {
        contador ++;
        return "Cc-" + contador;
    }

    @Override
    public BigDecimal transferir(BigDecimal valor, String contaDestino) {
        BigDecimal valorTransferencia = debitarSaldo(valor);

        return null;
    }



    @Override
    protected Conta procurarConta(String contaDestino) {
        return null;
    }

    public String getNumeroConta () {
        return numeroConta;
    }
}