package sistemavendas;

public class Produto {
    private int id;
    private String nome;
    private double preco;
    private int qtdEstoque;

    public Produto(int id, String nome, double preco, int qtdEstoque) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.qtdEstoque = qtdEstoque;
    }

    public int getId() { return id; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public int getQtdEstoque() { return qtdEstoque; }

    public boolean baixarEstoque(int qtd) {
        if (qtd > 0 && qtd <= qtdEstoque) {
            this.qtdEstoque -= qtd;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return nome + " - R$ " + preco + " (Estoque: " + qtdEstoque + ")";
    }
}
