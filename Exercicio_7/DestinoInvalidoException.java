package Exercicio_7;

public class DestinoInvalidoException extends Exception {

    private final String destino;

    public DestinoInvalidoException(String destino) {
        super("O destino '" + destino + "' nao consta na lista de destinos validos.");
        this.destino = destino;
    }

    public String getDestino() {
        return destino;
    }
}
