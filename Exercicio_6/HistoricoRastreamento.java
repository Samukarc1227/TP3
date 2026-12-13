package Exercicio_6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.LocalDateTime;

public class HistoricoRastreamento {

    private final List<Evento> eventos = new ArrayList<>();

    public HistoricoRastreamento(String statusInicial) {
        registrar(statusInicial);
    }

    public void registrar(String descricao) {
        eventos.add(new Evento(LocalDateTime.now(), descricao));
    }

    public String statusAtual() {
        return eventos.get(eventos.size() - 1).descricao();
    }

    public List<Evento> getEventos() {
        return Collections.unmodifiableList(eventos);
    }
}
