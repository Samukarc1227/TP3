package Exercicio_6;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record Evento(LocalDateTime momento, String descricao) {
    private static final DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public String formatado() {
        return String.format("%s - %s", momento.format(formato), descricao);
    }
}
