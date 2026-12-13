package Exercicio_9;

public class PainelPedidos {

    public static void main(String[] args) {

        String[] dias = {"Segunda-feira", "Terça-feira", "Quarta-feira", "Quinta-feira", "Sexta-feira"};
        int[] pedidosPorDia = {5, 8, 12, 7, 10};

        int totalSemanal = 0;
        int maiorTotal = 0;
        int indicePico = 0;

        for (int i = 0; i < pedidosPorDia.length; i++) {
            int totalDoDia = pedidosPorDia[i];
            System.out.printf("%s: %d pedidos%n", dias[i], totalDoDia);

            totalSemanal += totalDoDia;

            if (totalDoDia > maiorTotal) {
                maiorTotal = totalDoDia;
                indicePico = i;
            }
        }

        System.out.println();
        System.out.println("Total da semana: " + totalSemanal + " pedidos");
        System.out.println("Pico de demanda: " + dias[indicePico] + " (" + maiorTotal + " pedidos)");
    }
}
