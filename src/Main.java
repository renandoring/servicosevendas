import br.com.alura.servicoseprodutos.model.ProdutoVendavel;
import br.com.alura.servicoseprodutos.model.ServicoVendavel;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ProdutoVendavel vendavel = new ProdutoVendavel("Notebook", 1250.00, 10);
        ProdutoVendavel vendavel1 = new ProdutoVendavel("Roteador", 1100.00, 10);
        ProdutoVendavel vendavel2 = new ProdutoVendavel("Impressora", 250.00, 10);

        ArrayList<ProdutoVendavel> produtosVend = new ArrayList<>();

        produtosVend.add(vendavel);
        produtosVend.add(vendavel1);
        produtosVend.add(vendavel2);

        for (ProdutoVendavel produtoVendavel : produtosVend) {
            System.out.println(produtoVendavel);
        }

        ServicoVendavel servicoVendavel = new ServicoVendavel("Programador", 50.00, 10);
        ServicoVendavel servicoVendavel1 = new ServicoVendavel("Front-End", 250.00, 10);
        ServicoVendavel servicoVendavel2 = new ServicoVendavel("Back-End", 150.00, 10);

        ArrayList<ServicoVendavel> servicosVend = new ArrayList<>();

        servicosVend.add(servicoVendavel);
        servicosVend.add(servicoVendavel1);
        servicosVend.add(servicoVendavel2);

        for (ServicoVendavel servicoVendavel3 : servicosVend) {
            System.out.println(servicoVendavel3);
        }
    }
}