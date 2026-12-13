package Exercicio_5;

public abstract class Pedido implements Status {

    protected static final double VALOR_POR_QUILO = 8.50;

    private final int id;
    private final String cliente;
    private final double peso;
    private StatusEntrega status = StatusEntrega.PENDENTE;

    public Pedido(int id, String cliente, double peso) {
        this.id = id;
        this.cliente = cliente;
        this.peso = peso;
    }

    public int getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public double getPeso() {
        return peso;
    }

    public StatusEntrega getStatus() {
        return status;
    }

    public void setStatus(StatusEntrega status) {
        this.status = status;
    }

    protected double calcularCustoBase() {
        return peso * VALOR_POR_QUILO;
    }

    public abstract double calcularCustoTotal();

    @Override
    public String statusAtual() {
        return String.format("Pedido %d - Cliente: %s - Peso: %.2f kg - Status: %s",
                id, cliente, peso, status.statusAtual());
    }
}
