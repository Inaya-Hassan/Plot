public class CornerPlot extends Plot {
    private double CornerPlotRate = 0.08; 

    public CornerPlot(PlotType type) {
	//super(PlotType.RES_5_MARLA, 1000000.0, 250.0);
        super(type);
        applyCornerPlotRate();
    }

    private void applyCornerPlotRate() {
        double newPrice = getPrice() * (1 + CornerPlotRate);
        setPrice(newPrice);
    }

    @Override
    public String toString() {
        return super.toString() + " (Corner Plot)";
    }
}
