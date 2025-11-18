package Product.SingleProduct;

import Product.Product;

public class SingleProduct extends Product{
    
    protected Double weight;
    public SingleProduct() {
        super();
        weight = 0.0;
    }
    
    public SingleProduct(String name, String description, Double weight) {
        super(name, description);
        this.weight = weight;
    }

    public void setWeight(Double weight){
        this.weight = weight;
    }

    public Double getWeight(){
        return this.weight;
    }
}
