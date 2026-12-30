    package conta;

    import cliente.Cliente;
    import exception.SaldoInsuficienteException;
    import transacao.TipoTransacao;
    import transacao.Transacao;

    import java.math.BigDecimal;
    import java.util.ArrayList;
    import java.util.List;

    public abstract class Conta {
        private final String titular;
        private BigDecimal saldo;
        private final Cliente cliente;
        private List<Transacao> transacoes;

        public Conta (String titular, Cliente cliente) {
            this.titular = titular;
            this.cliente = cliente;
            this.saldo = BigDecimal.ZERO;
            this.transacoes = new ArrayList<>();
        }

        public void sacar(BigDecimal valor) {
            BigDecimal valorNormalizado = normalizarValor(valor);
            setSaldo(debitarSaldo(valorNormalizado));
            registrarOperacao(TipoTransacao.SAQUE, valorNormalizado);
        }

        public void depositar (BigDecimal valor) {
            somarSaldo(valor);
            registrarOperacao(TipoTransacao.DEPOSITO, valor);
        }

        public String extrato() {
            if (transacoes.isEmpty()) {
                return "\nNão existem movimentacões nesta conta";
            }

            StringBuilder sb = new StringBuilder().append("\n===================== EXTRATO =====================\n");

            for (Transacao t : transacoes) {
                sb.append(t);
            }
            sb.append("---------------------------------------------------\nSaldo Atual:                         R$          %.2f".formatted(saldo) );
            return sb.toString();
        }

        public abstract BigDecimal transferir(BigDecimal valor, String contaDestino);

        protected abstract Conta procurarConta(String contaDestino);

        protected BigDecimal debitarSaldo(BigDecimal valor) {
            normalizarValor(valor);
            if (getSaldo().compareTo(valor) < 0) {
                throw new SaldoInsuficienteException("Saldo insuficiente para realizar a operacão");
            }
            return saldo.subtract(valor);
        }

        private BigDecimal normalizarValor (BigDecimal valor) {
            validarValor(valor);
            return valor.setScale(2);
        }

        private void validarValor (BigDecimal valor) {
            //Verificacao: Null, Zero e Negativo
            if (valor == null || valor.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("O valor da operação deve ser maior que zero (R$ 0,00).");
            }
            //Verificacao: 3 casas decimais
            if (valor.stripTrailingZeros().scale() > 2 ){
                throw new IllegalArgumentException("O valor informado deve ter no máximo 2 casas decimais (exemplo: 10,50)");
            }
        }

        protected void registrarOperacao(TipoTransacao tipoTransacao, BigDecimal valor) {
            Transacao transacao = new Transacao(tipoTransacao, valor);
            transacoes.add(transacao);
        }

        protected void somarSaldo (BigDecimal valor) {
            validarValor(valor);
            setSaldo(saldo.add(valor));
        }


        public String getTitular() {
            return titular;
        }

        public BigDecimal getSaldo() {
            return saldo;
        }

        public Cliente getCliente() {
            return cliente;
        }

        protected List<Transacao> getTransacoes() {
            return transacoes;
        }

        private void setSaldo(BigDecimal saldo) {
            this.saldo = saldo;
        }
    }
