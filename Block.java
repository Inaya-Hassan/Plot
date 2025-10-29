public class Block {

    	private String name;
    	private Plot[] plots;
    	private Park park;
    	private CommercialMarket market;

    	public Block(String name, int numPlots) {
        	this.name = name;
        	this.plots = new Plot[numPlots];
        	this.park = new Park(name + " Park", 500.0);
        	this.market = new CommercialMarket(name + " Market", 5);
    	}

    	public void addPlot(int index, Plot p) {
        	if (index >= 0 && index < plots.length) {
            		plots[index] = p;
        	}
    	}

    	public void showBlockDetails() {
        	System.out.println("Block: " + name);

        for (int i = 0; i < plots.length; i++) {
            if (plots[i] != null) {
                System.out.println("  Plot " + (i + 1) + ": " + plots[i]);
            }
        }

        System.out.println("  " + park);
        market.showShops();
    }
}
