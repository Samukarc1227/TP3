package Exercicio_6;

import java.util.List;

public class PedidoPadrao extends Pedido implements Rastreavel {

    private final HistoricoRastreamento historico = new HistoricoRastreamento("Pedido criado");

    public PedidoPadrao(int id, String cliente, double peso) {
        super(id, cliente, peso);
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase();
    }

    @Override
    public String statusAtual() {
        return String.format("Pedido padrao #%d de %s: %s",
                getId(), getCliente(), historico.statusAtual());
    }

    public void registrarStatus(String descricao) {
        historico.registrar(descricao);
    }

    public List<Evento> getHistorico() {
        return historico.getEventos();
    }
}