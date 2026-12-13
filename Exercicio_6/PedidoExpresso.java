package Exercicio_6;

import java.util.List;

public class PedidoExpresso extends Pedido implements Rastreavel {

    private final double taxaUrgencia;
    private final HistoricoRastreamento historico = new HistoricoRastreamento("Pedido criado");

    public PedidoExpresso(int id, String cliente, double peso, double taxaUrgencia) {
        super(id, cliente, peso);
        this.taxaUrgencia = taxaUrgencia;
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase() + taxaUrgencia;
    }

    @Override
    public String statusAtual() {
        return String.format("Pedido expresso #%d de %s (prioridade): %s",
                getId(), getCliente(), historico.statusAtual());
    }

    public void registrarStatus(String descricao) {
        historico.registrar(descricao);
    }

    public List<Evento> getHistorico() {
        return historico.getEventos();
    }
}
