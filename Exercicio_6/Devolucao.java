package Exercicio_6;

import java.util.List;

public class Devolucao implements Rastreavel {

    private final int id;
    private final String motivo;
    private final HistoricoRastreamento historico = new HistoricoRastreamento("Devolução solicitada");

    public Devolucao(int id, String motivo) {
        this.id = id;
        this.motivo = motivo;
    }

    @Override
    public String statusAtual() {
        return String.format("Devolução #%d (%s): %s", id, motivo, historico.statusAtual());
    }

    public void registrarStatus(String descricao) {
        historico.registrar(descricao);
    }

    public List<Evento> getHistorico() {
        return historico.getEventos();
    }
}
