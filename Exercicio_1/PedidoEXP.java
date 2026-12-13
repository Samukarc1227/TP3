public class PedidoEXP extends Pedido {

    private static int valorKG = 0;

    private final double taxaEntrega;

    public PedidoEXP(int id, String cliente, double peso, double taxaEntrega) {
        super(id, cliente, peso);
        this.taxaEntrega = taxaEntrega;
    }

    public double getTaxaEntrega() {
        return taxaEntrega;
    }

    public double calcularValorTotal() {
        return (getPeso() * valorKG) + taxaEntrega;
    }
}