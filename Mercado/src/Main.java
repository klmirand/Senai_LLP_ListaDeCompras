
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner ler = new Scanner(System.in);
    static ArrayList<ListaCompra> listas = new ArrayList<>();

    public static void main(String[] args) {

        int opcao;

        do {

            System.out.println("\n.-------------------.");
            System.out.println("| Gestão de compras |");
            System.out.println("'-------------------'");
            System.out.println("1. Nova lista");
            System.out.println("2. Fazer compras");
            System.out.println("3. Relatório");
            System.out.println("0. Sair");

            System.out.print("\n>> Opção: ");
            opcao = Integer.parseInt(ler.nextLine());

            switch (opcao) {
                case 1:
                    novaLista();
                    break;
                case 2:
                    fazerCompras();
                    break;
                case 3:
                    relatorio();
                    break;
                case 0:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);
    }

    public static void novaLista() {

        String data = LocalDate.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        String nomePadrao = "lista_" + data;

        System.out.print("\n>> Nova lista, informe o nome [" + nomePadrao + "]: ");

        String nome = ler.nextLine();

        if (nome.isEmpty()) {
            nome = nomePadrao;
        }

        ListaCompra lista = new ListaCompra(nome);

        while (true) {

            System.out.println("\n>> ---Informe o item---------");

            System.out.print("Descrição: ");
            String descricao = ler.nextLine();

            if (descricao.isEmpty()) {
                break;
            }

            System.out.print("Unidade (UN, KG, LT, CX): ");
            String unidade = ler.nextLine().toUpperCase();

            System.out.print("Quantidade: ");
            double quantidade = Double.parseDouble(ler.nextLine());

            lista.adicionarItem(
                    new Item(descricao, unidade, quantidade)
            );
        }

        listas.add(lista);

        System.out.println(">> ---Lista salva!---------");
    }

    public static void fazerCompras() {

        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista cadastrada.");
            return;
        }

        ListaCompra lista = selecionarLista();

        System.out.println("\n>> ---Fazer compras [" +
                lista.getNome() + "]---");

        double total = 0;

        for (int i = 0; i < lista.getItens().size(); i++) {

            Item item = lista.getItens().get(i);

            System.out.println("\n(" + (i + 1) + "/" +
                    lista.getItens().size() + ")");

            System.out.println("Produto: " +
                    item.getDescricao());

            System.out.println("Quantidade: " +
                    item.getQuantidade() + " " +
                    item.getUnidade());

            System.out.print("Preço: ");
            double preco =
                    Double.parseDouble(ler.nextLine());

            if (preco == 0) {
                continue;
            }

            System.out.print("Quantidade comprada [" +
                    item.getQuantidade() + "]: ");

            String entrada = ler.nextLine();

            double qtd;

            if (entrada.isEmpty()) {
                qtd = item.getQuantidade();
            } else {
                qtd = Double.parseDouble(entrada);
            }

            item.setPreco(preco);
            item.setQuantidadeComprada(qtd);

            total += item.getTotal();

            System.out.printf("Total item: R$ %.2f\n",
                    item.getTotal());
        }

        System.out.println("\n>> ---Total------------------");
        System.out.printf("R$: %.2f\n", total);
    }

    public static void relatorio() {

        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista cadastrada.");
            return;
        }

        ListaCompra lista = selecionarLista();

        System.out.println("\n>> ---Relatório [" +
                lista.getNome() + "]---");

        System.out.println(
                "Item, Descrição, Qtd, UN, Preço, Total");

        double totalGeral = 0;

        int contador = 1;

        for (Item item : lista.getItens()) {

            System.out.printf(
                    "%d, %s, %.2f, %s, %.2f, %.2f\n",
                    contador++,
                    item.getDescricao(),
                    item.getQuantidadeComprada(),
                    item.getUnidade(),
                    item.getPreco(),
                    item.getTotal()
            );

            totalGeral += item.getTotal();
        }

        System.out.printf(
                "0, TOTAL, -, -, -, %.2f\n",
                totalGeral
        );
    }

    public static ListaCompra selecionarLista() {

        System.out.println("\nListas disponíveis:");

        for (int i = 0; i < listas.size(); i++) {
            System.out.println(
                    (i + 1) + ". " +
                            listas.get(i).getNome()
            );
        }

        System.out.print("Escolha: ");

        int opcao =
                Integer.parseInt(ler.nextLine());

        return listas.get(opcao - 1);
    }
}