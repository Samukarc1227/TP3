package Exercicio_2;

public abstract class Pedido {
    
    protected static final double TAXA_ENTREGA_KG = 5.00;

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

    public double calcularValorTotal() {
        return (peso * TAXA_ENTREGA_KG);
    }

    public abstract double calcularValorTotalComTaxa();
}
