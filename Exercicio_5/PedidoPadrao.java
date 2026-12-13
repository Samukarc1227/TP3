package Exercicio_5;

public class PedidoPadrao extends Pedido {

    public PedidoPadrao(int id, String cliente, double peso) {
        super(id, cliente, peso);
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase();
    }
}
