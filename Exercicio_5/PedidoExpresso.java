package Exercicio_5;

public class PedidoExpresso extends Pedido {

    private final double taxaUrgencia;

    public PedidoExpresso(int id, String cliente, double peso, double taxaUrgencia) {
        super(id, cliente, peso);
        this.taxaUrgencia = taxaUrgencia;
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase() + taxaUrgencia;
    }
}
