public class Item {

    private String descricao;
    private String unidade;
    private double quantidade;

    private double preco;
    private double quantidadeComprada;

    public Item(String descricao, String unidade, double quantidade) {
        this.descricao = descricao;
        this.unidade = unidade;
        this.quantidade = quantidade;
        this.preco = 0;
        this.quantidadeComprada = quantidade;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getUnidade() {
        return unidade;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public double getPreco() {
        return preco;
    }

    public double getQuantidadeComprada() {
        return quantidadeComprada;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setQuantidadeComprada(double quantidadeComprada) {
        this.quantidadeComprada = quantidadeComprada;
    }

    public double getTotal() {
        return preco * quantidadeComprada;
    }
}