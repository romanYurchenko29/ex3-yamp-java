package Product;

public class Product {
    protected String name;
    protected String description;

    public Product() {
        this.name = "unnamed";
        this.description = "description";
    }

    protected Product(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }

    public void setName(String other) {
        this.name = other;
    }

    public void setDescription(String other) {
        this.description = other;
    }
}
