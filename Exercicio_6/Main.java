package Exercicio_6;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        PedidoPadrao pedido1 = new PedidoPadrao(1, "Ana", 4);
        pedido1.registrarStatus("Saiu para entrega");
        pedido1.registrarStatus("Entregue");

        PedidoExpresso pedido2 = new PedidoExpresso(2, "Maria", 2.5, 15.00);
        pedido2.registrarStatus("Em transito");

        PedidoPadrao pedido3 = new PedidoPadrao(3, "Carlos", 1.2);

        Devolucao devolucao1 = new Devolucao(10, "Produto com defeito");

        Devolucao devolucao2 = new Devolucao(11, "Tamanho errado");
        devolucao2.registrarStatus("Recebida no deposito");

        List<Rastreavel> rastreaveis = new ArrayList<>();
        rastreaveis.add(pedido1);
        rastreaveis.add(pedido2);
        rastreaveis.add(pedido3);
        rastreaveis.add(devolucao1);
        rastreaveis.add(devolucao2);

        for (Rastreavel item : rastreaveis) {
            System.out.println(item.statusAtual());
        }

        System.out.println();
        System.out.println("Historico do pedido 1:");
        for (Evento evento : pedido1.getHistorico()) {
            System.out.println(" " + evento.formatado());
        }

        System.out.println();
        System.out.println("Historico da devolucao 11:");
        for (Evento evento : devolucao2.getHistorico()) {
            System.out.println(" " + evento.formatado());
        }
    }
}
