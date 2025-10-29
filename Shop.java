public class Shop {

	private static int counter = 1;
	private int shopId;
    	private double price;
    	private boolean isAvailable;
	private PlotType type;


    	public Shop(PlotType type) {
        	this.shopId = counter++;
        	this.type = type;
        	this.price = type.getPrice(); 
        	this.isAvailable = true;
    	}

    	public boolean book() {
        	if (isAvailable) {
            		isAvailable = false;
            			return true;
        	}
        return false;
    	}

    	public boolean cancel() {
        	if (!isAvailable) {
            		isAvailable = true;
            			return true;
        }
        return false;
    	}

    	@Override
    	public String toString() {
    		String status;
			if(isAvailable) {
				status = "Available";
			} else {
				status = "Booked";
			}

       return String.format("Shop %d  Type: %s Price %.2f  %s", shopId, type, price, status);
    }
}
