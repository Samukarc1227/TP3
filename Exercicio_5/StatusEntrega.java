package Exercicio_5;

public enum StatusEntrega implements Status {
    PENDENTE("Pendente"),
    EM_TRANSITO("Em trânsito"),
    ENTREGUE("Entregue");

    private final String descricao;

    StatusEntrega(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String statusAtual() {
        return descricao;
    }
    
}
