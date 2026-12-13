package Exercicio_3;

public class PedidoEconomico extends Pedido {

    public PedidoEconomico(int id, String cliente, double peso) {
        super(id, cliente, peso);
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase();
    }
}
