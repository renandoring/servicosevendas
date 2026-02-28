package br.com.alura.servicoseprodutos.model;

public class ServicoVendavel implements Vendavel {
    private String nameService = "Developer";
    private double priceService = 80.0;
    private int hourService = 0;

    public String getNameService() {
        return nameService;
    }

    public double getPriceService() {
        return priceService;
    }

    public int getQuantityService() {
        return hourService;
    }

    public void setQuantityService(int quantityService) {
        this.hourService = quantityService;
    }

    @Override
    public double dobraVenda() {
        double receivePriceService = priceService * hourService;
        System.out.println("You hired my services, send you the details below." +
                "\nProduct: " + nameService +
                "\nHours services: " + hourService +
                "\nPrice of my services per hour: " + priceService +
                "\nTotal price of my services: " + receivePriceService);
        return 0;
    }
}
