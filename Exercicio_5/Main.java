package Exercicio_5;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        PedidoPadrao pedido1 = new PedidoPadrao(1, "Samuel", 4);
        pedido1.setStatus(StatusEntrega.ENTREGUE);

        PedidoExpresso pedido2 = new PedidoExpresso(2, "Maya", 2.5, 15.00);
        pedido2.setStatus(StatusEntrega.EM_TRANSITO);

        PedidoPadrao pedido3 = new PedidoPadrao(3, "Diego", 1.2);

        Devolucao devolucao1 = new Devolucao(10, "Produto com defeito");

        Devolucao devolucao2 = new Devolucao(11, "Tamanho errado");
        devolucao2.receberNoDeposito();

        List<Status> rastreaveis = new ArrayList<>();
        rastreaveis.add(pedido1);
        rastreaveis.add(pedido2);
        rastreaveis.add(pedido3);
        rastreaveis.add(devolucao1);
        rastreaveis.add(devolucao2);

        for (Status item : rastreaveis) {
            System.out.println(item.statusAtual());
        }
    }
}