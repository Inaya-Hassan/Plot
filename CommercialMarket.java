public class CommercialMarket {
    private String name;
    private Shop[] shops;

    public CommercialMarket(String name, int numShops) {
        this.name = name;
        this.shops = new Shop[numShops];
        for (int i = 0; i < numShops; i++) {
            shops[i] = new Shop(PlotType.COMM_SHOP);  // using enum-based Shop
        }
    }

    public void showShops() {
        System.out.println("Market: " + name);
        for (int i = 0; i < shops.length; i++) {
            System.out.println("  " + shops[i]);
        }
    }
}
