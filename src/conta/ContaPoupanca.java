package conta;

import cliente.Cliente;
import transacao.TipoTransacao;

import java.math.BigDecimal;

public class ContaPoupanca extends Conta{

    private static long contador = 1000L;
    private final String numeroConta;

    public ContaPoupanca (String titular, Cliente cliente) {
        super(titular, cliente);
        numeroConta = gerarNumeroConta();
    }

    private String gerarNumeroConta () {
        contador ++;
        return "Cp-" + contador;
    }

    @Override
    public void sacar(BigDecimal valor) {
        registrarOperacao(TipoTransacao.SAQUE, valor);
    }

    @Override
    public BigDecimal transferir(BigDecimal valor, String contaDestino) {
        return null;
    }

    @Override
    public Conta procurarConta (String contaDestino) {
        return null;
    }
}
