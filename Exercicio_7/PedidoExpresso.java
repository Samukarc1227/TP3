package Exercicio_7;

public class PedidoExpresso extends Pedido {

    private final double taxaUrgencia;

    public PedidoExpresso(int id, String cliente, double peso, String destino, double taxaUrgencia) throws DestinoInvalidoException {
        super(id, cliente, peso, destino);
        this.taxaUrgencia = taxaUrgencia;
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase() + taxaUrgencia;
    }
}
