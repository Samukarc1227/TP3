package Exercicio_2;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Pedido> pedidos = List.of(
                new PedidoExpresso(1, "Samuel", 2.5, 15.00),
                new PedidoExpresso(2, "Maya", 10, 30.00),
                new PedidoPadrao(3, "Diego", 4)
        );

        for (Pedido pedido : pedidos) {
            System.out.printf("%s %d (%s): R$ %.2f%n",
                    pedido.getClass().getSimpleName(),
                    pedido.getId(),
                    pedido.getCliente(),
                    pedido.calcularValorTotalComTaxa());
        }
    }
}