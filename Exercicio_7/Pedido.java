package Exercicio_7;

import java.util.List;

public abstract class Pedido {

    protected static final double VALOR_POR_QUILO = 8.50;

    private static final List<String> DESTINOS_VALIDOS =
            List.of("Sao Paulo", "Rio de Janeiro", "Belo Horizonte", "Curitiba", "Brasilia");

    private final int id;
    private final String cliente;
    private final double peso;
    private final String destino;

    public Pedido(int id, String cliente, double peso, String destino) throws DestinoInvalidoException {
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero. Valor recebido: " + peso);
        }

        this.id = id;
        this.cliente = cliente;
        this.peso = peso;
        this.destino = validarDestino(destino);
    }

    private static String validarDestino(String destino) throws DestinoInvalidoException {
        if (destino != null) {
            for (String valido : DESTINOS_VALIDOS) {
                if (valido.equalsIgnoreCase(destino.trim())) {
                    return valido;
                }
            }
        }

        throw new DestinoInvalidoException(destino);
    }

    public static List<String> getDestinosValidos() {
        return DESTINOS_VALIDOS;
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

    public String getDestino() {
        return destino;
    }

    protected double calcularCustoBase() {
        return peso * VALOR_POR_QUILO;
    }

    public abstract double calcularCustoTotal();
}
