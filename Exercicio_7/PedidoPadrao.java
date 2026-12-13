package Exercicio_7;

public class PedidoPadrao extends Pedido {

    public PedidoPadrao(int id, String cliente, double peso, String destino) throws DestinoInvalidoException {
        super(id, cliente, peso, destino);
    }

    @Override
    public double calcularCustoTotal() {
        return calcularCustoBase();
    }
}
