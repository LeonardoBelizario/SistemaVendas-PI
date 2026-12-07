package sistemavendas;

public class Venda {
    private int id;
    private String dataVenda;
    private Cliente cliente;
    private Produto produto;
    private int quantidade;
    private double valorTotal;

    public Venda(int id, String dataVenda, Cliente cliente, Produto produto, int quantidade) {
        this.id = id;
        this.dataVenda = dataVenda;
        this.cliente = cliente;
        this.produto = produto;
        this.quantidade = quantidade;
        this.valorTotal = calcularTotal();
    }

    public double calcularTotal() {
        return this.produto.getPreco() * this.quantidade;
    }

    public void finalizarVenda() {
        if (produto.baixarEstoque(quantidade)) {
            System.out.println("Venda registrada com sucesso!");
            System.out.println("Data: " + dataVenda + " | Cliente: " + cliente.getNome());
            System.out.println("Produto: " + produto.getNome() + " | Qtd: " + quantidade);
            System.out.println("Total: R$ " + valorTotal);
            System.out.println("Estoque atualizado: " + produto.getQtdEstoque());
        } else {
            System.out.println("Erro: Estoque insuficiente.");
        }
    }
}
