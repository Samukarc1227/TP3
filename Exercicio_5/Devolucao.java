package Exercicio_5;

public class Devolucao implements Status {
    
    private final int id;
    private final String motivo;
    private boolean recebidaNoDeposito;

    public Devolucao(int id, String motivo) {
        this.id = id;
        this.motivo = motivo;
    }

    public void receberNoDeposito() {
        this.recebidaNoDeposito = true;
    }

    @Override
    public String statusAtual() {
        String situacao = recebidaNoDeposito ? "Recebida no depósito" : "Aguardando recebimento no depósito";
        return "Devolução ID: " + id + ", Motivo: " + motivo + ", Situação: " + situacao;
    }
}
