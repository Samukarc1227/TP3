package Exercicio_3;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Pedido> pedidos = List.of(
            new PedidoExpresso(1, "Maria", 2.5, 15.00),
            new PedidoExpresso(2, "Joao", 10, 30.00),
            new PedidoPadrao(3, "Ana", 4),
            new PedidoPadrao(4, "Carlos", 1.2)
        );

        double total = 0;

        for (Pedido pedido : pedidos) {
            double custo = pedido.calcularCustoTotal();
            total += custo;

            System.out.printf("%s %d (%s): R$ %.2f%n",
                    pedido.getClass().getSimpleName(),
                    pedido.getId(),
                    pedido.getCliente(),
                    custo);
        }

        System.out.printf("Total geral: R$ %.2f%n", total);
    }
}
