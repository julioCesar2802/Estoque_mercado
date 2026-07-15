package entities;

public record MovimentacaoEstoque(
    int idProduto,
    String tipo,
    int quantidade,
    String data
) {
    @Override
    public String toString() {
        return "Produto ID: " + idProduto + " | Tipo: " + tipo
                + " | Qtd: " + quantidade + " | Data: " + data;
    }
}
