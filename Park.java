public class Park {
    private String name;
    private double area;

    public Park(String name, double area) {
        this.name = name;
        this.area = area;
    }

    @Override
    public String toString() {
        return String.format("Park: %s | Area: %.2f sq ft", name, area);
    }
}

