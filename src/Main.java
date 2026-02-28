import br.com.alura.servicoseprodutos.model.ProdutoVendavel;
import br.com.alura.servicoseprodutos.model.ServicoVendavel;

public class Main {
    public static void main(String[] args) {

        ProdutoVendavel vendavel = new ProdutoVendavel();

        System.out.println("\n\n");

        vendavel.getPriceProduct();
        vendavel.setQuantityProduct(10);
        vendavel.dobraVenda();

        System.out.println("\n\n");

        ServicoVendavel servico = new ServicoVendavel();

        servico.getNameService();
        servico.getPriceService();
        servico.setQuantityService(10);
        servico.getPriceService();
        servico.dobraVenda();

    }
}