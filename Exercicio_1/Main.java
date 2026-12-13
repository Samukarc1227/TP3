public class Main {
    public static void main(String[] args) {
        PedidoEXP pedido1 = new PedidoEXP(1, "Samuel", 2.5, 15.00);
        PedidoEXP pedido2 = new PedidoEXP(2, "Maya", 10, 30.00);

        System.out.printf("Pedido %d (%s): R$ %.2f%n", pedido1.getId(), pedido1.getCliente(), pedido1.calcularValorTotal());
        System.out.printf("Pedido %d (%s): R$ %.2f%n", pedido2.getId(), pedido2.getCliente(), pedido2.calcularValorTotal());
    }
}