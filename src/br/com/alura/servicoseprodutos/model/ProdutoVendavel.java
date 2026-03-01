package br.com.alura.servicoseprodutos.model;

public class ProdutoVendavel implements Vendavel {
    private String nameProduct;
    private double priceProduct = 0;
    private int quantityProduct = 0;

    public double getPriceProduct() {
        return priceProduct;
    }

    public int getQuantityProduct() {
        return quantityProduct;
    }

    public void setQuantityProduct(int quantityProduct) {
        this.quantityProduct = quantityProduct;
    }

    public String getNameProduct() {
        return nameProduct;
    }

    public ProdutoVendavel(String nameProduct, double priceProduct, int quantityProduct) {
        this.nameProduct = nameProduct;
        this.priceProduct = priceProduct;
        this.quantityProduct = quantityProduct;
    }

    @Override
    public double dobraVenda() {
        double saleProduct = priceProduct * quantityProduct;
        System.out.println("You bought the products below: " +
                "\nProduct: " + nameProduct +
                "\nQuantity of products: " + quantityProduct +
                "\nPrice of products: " + priceProduct +
                "\nTotal price of products: " + saleProduct);
        return 0;
    }

    @Override
    public String toString() {
        return "Nome do produto: " + getNameProduct() +
                "\nQuantidade:" + getQuantityProduct() +
                "\nPreço do produto R$: " + getPriceProduct() + "\n";
    }
}
