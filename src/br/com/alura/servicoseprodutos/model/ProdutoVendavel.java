package br.com.alura.servicoseprodutos.model;

public class ProdutoVendavel implements Vendavel {
    private String nameProduct = "My Book";
    private double priceProduct = 50.00;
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
}
