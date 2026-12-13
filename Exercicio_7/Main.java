package Exercicio_7;

import java.util.List;

public class Main {

    private record Tentativa(int id, String cliente, double peso, String destino) {
    }

    public static void main(String[] args) {

        List<Tentativa> tentativas = List.of(
                new Tentativa(1, "Samuel", 4, "Poços de Caldas"),
                new Tentativa(2, "Maria", 0, "Marco Divisorio"),
                new Tentativa(3, "Carlos", -2.5, "Vila Togny"),
                new Tentativa(4, "Joao", 3, "Manaus"),
                new Tentativa(5, "Paula", 7.5, "belo horizonte")
        );

        for (Tentativa t : tentativas) {
            try {
                Pedido pedido = new PedidoPadrao(t.id(), t.cliente(), t.peso(), t.destino());

                System.out.printf("Pedido %d criado para %s (destino: %s). Custo: R$ %.2f%n",
                        pedido.getId(), pedido.getCliente(), pedido.getDestino(), pedido.calcularCustoTotal());

            } catch (IllegalArgumentException e) {
                System.out.println("Peso invalido: " + e.getMessage());

            } catch (DestinoInvalidoException e) {
                System.out.println("Destino invalido: " + e.getMessage());

            } finally {
                System.out.println("Tentativa de criacao do pedido " + t.id() + " concluida.");
                System.out.println();
            }
        }
    }
}
