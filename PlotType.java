public enum PlotType {
    RES_5_MARLA(4000000.0, 100.0),   
    RES_10_MARLA(7500000.0, 200.0),
    RES_1_KANAL(14000000.0, 400.0),
    COMM_SHOP(3000000.0, 50.0),
    COMM_OFFICE(5000000.0, 80.0),
    PARKING(200000.0, 30.0);

    private final double price;
    private final double area;

    PlotType(double price, double area) {
        this.price = price;
        this.area = area;
    }

    public double getPrice() {
        return price;
    }

    public double getArea() {
        return area;
    }
}
