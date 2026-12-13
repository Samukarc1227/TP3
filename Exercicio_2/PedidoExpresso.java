package Exercicio_2;

public class PedidoExpresso extends Pedido {

    private final double taxaUrgencia;

    public PedidoExpresso(int id, String cliente, double peso, double taxaUrgencia) {
        super(id, cliente, peso);
        this.taxaUrgencia = taxaUrgencia;
    }

    public double getTaxaUrgencia() {
        return taxaUrgencia;
    }

    @Override
    public double calcularValorTotalComTaxa() {
        return calcularValorTotal() + taxaUrgencia;
    }
}
