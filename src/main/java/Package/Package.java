package Package;

public class Package {
    protected String name;
    protected Double weight;

    public Package() {
        name = "unnamed";
        weight = 0.0;
    }

    public Package(String name, Double weight) {
        this.name = name;
        this.weight = weight;
    }

    public String getName() {
        return this.name;
    }

    public Double getWeight() {
        return this.weight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }
}
