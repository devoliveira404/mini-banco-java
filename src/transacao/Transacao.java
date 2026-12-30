package transacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record Transacao(LocalDateTime data, TipoTransacao tipoTransacao, BigDecimal valor ) {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public Transacao (TipoTransacao tipoTransacao, BigDecimal valor) {
        this(LocalDateTime.now(), tipoTransacao, valor);
    }

    @Override
    public String toString() {
        return "%s | %-13s | R$ %13.2f\n".formatted(data.format(FORMATTER), tipoTransacao, valor);
    }
}
