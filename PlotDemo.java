public class PlotDemo {
	public static void main (String args[] ) {

		Plot p = new Plot (PlotType.RES_5_MARLA);
		Plot p1 = new Plot (PlotType.RES_10_MARLA);
		Plot p3 = new Plot(PlotType.COMM_OFFICE);
		System.out.println(p);
		

		System.out.println("Plot is Available? " + p.bookPlot());
        	System.out.println(p);
		System.out.println("Plot is Available? " + p.isAvailable()); 
        	System.out.println(p);
       		System.out.println("Plot is Available? " + p1.cancelBooking()); 
       		System.out.println(p1);


		//Testing Corner Plot 
		CornerPlot c = new CornerPlot(PlotType.RES_5_MARLA);
		System.out.println("CornerPlot is Available? " + c.bookPlot());
        	System.out.println(c);



		//Testing Park
		Park park = new Park("Dream Park", 500.0);
		System.out.println(park);



		//Testing Shop
		Shop s1 = new Shop(PlotType.COMM_SHOP);
		System.out.println(s1);

	}



}