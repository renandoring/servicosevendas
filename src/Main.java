import br.com.alura.servicoseprodutos.model.ProdutoVendavel;
import br.com.alura.servicoseprodutos.model.ServicoVendavel;
import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws IOException {

        //INICIANDO JSON
        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();

        ArrayList<ProdutoVendavel> produtosVend = new ArrayList<>();
        ArrayList<ServicoVendavel> servicosVend = new ArrayList<>();

        ProdutoVendavel vendavel = new ProdutoVendavel("Notebook", 1250.00, 10);
        ProdutoVendavel vendavel1 = new ProdutoVendavel("Roteador", 1100.00, 10);
        ProdutoVendavel vendavel2 = new ProdutoVendavel("Impressora", 250.00, 10);

        ServicoVendavel servicoVendavel = new ServicoVendavel("Programador", 50.00, 10);
        ServicoVendavel servicoVendavel1 = new ServicoVendavel("Front-End", 250.00, 10);
        ServicoVendavel servicoVendavel2 = new ServicoVendavel("Back-End", 150.00, 10);

        produtosVend.add(vendavel);
        produtosVend.add(vendavel1);
        produtosVend.add(vendavel2);

        servicosVend.add(servicoVendavel);
        servicosVend.add(servicoVendavel1);
        servicosVend.add(servicoVendavel2);

        for (ProdutoVendavel produtoVendavel : produtosVend) {
            System.out.println(produtoVendavel);
        }

        for (ServicoVendavel servicoVendavel3 : servicosVend) {
            System.out.println(servicoVendavel3);
        }

        //WRITING JSON
        try (FileWriter escritaJson = new FileWriter("serveprodut.json")){
            escritaJson.write(gson.toJson(produtosVend));
            escritaJson.close();//FECHAMENTO FileWriter
            System.out.println("Arquivo gerado com sucesso!");
            System.out.println("Total salvo: " + servicosVend.size() + produtosVend.size());
        } catch (IOException ex) {
            System.out.println("Erro ao gerar JSON!" +  ex.getMessage());
        }

       /* //CRIANDO ARQUIVO DE TEXTO
        FileWriter file = new FileWriter("arquivo.txt");
        file.write(servicosVend.toString());
        //ESCREVENDO SEU ARQUIVO DE TEXTO
        file.close();//FECHANDO O ESCRITOR*/
    }
}