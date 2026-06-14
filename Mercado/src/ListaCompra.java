
import java.util.ArrayList;

public class ListaCompra {

    private String nome;
    private ArrayList<Item> itens;

    public ListaCompra(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public ArrayList<Item> getItens() {
        return itens;
    }

    public void adicionarItem(Item item) {
        itens.add(item);
    }
}