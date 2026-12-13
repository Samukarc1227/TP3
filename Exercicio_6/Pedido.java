package Exercicio_6;

public abstract class Pedido {

    protected static final double VALOR_POR_QUILO = 8.50;

    private final int id;
    private final String cliente;
    private final double peso;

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

    protected double calcularCustoBase() {
        return peso * VALOR_POR_QUILO;
    }

    public abstract double calcularCustoTotal();
}
