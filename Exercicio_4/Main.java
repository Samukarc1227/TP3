package Exercicio_4;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<Pedido> pedidos = List.of(
            new PedidoExpresso(1, "Samuel", 2.5, 15.00),
            new PedidoExpresso(2, "Maya", 10, 30.00),
            new PedidoPadrao(3, "Diego", 4),
            new PedidoPadrao(4, "Carlos", 1.2)
        );

        double total = 0;

        for (Pedido pedido : pedidos) {
            total += pedido.calcularCustoTotal();
        }

        System.out.printf("Total geral: R$ %.2f%n", total);
        
    }
}
