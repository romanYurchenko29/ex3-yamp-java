package PackagedProduct.PackagedWeightedProduct;

import Package.Package;
import Product.WeightedProduct.WeightedProduct;

public class PackagedWeightedProduct extends WeightedProduct {

    protected Package pack;
    protected Double weight;

    PackagedWeightedProduct() {
        super();
        this.pack = new Package();
        this.weight = 0.0;
    }

    PackagedWeightedProduct(WeightedProduct weightedProduct, Double weight, Package pack) {
        super(weightedProduct.getName(), weightedProduct.getDescription());
        this.weight = weight;
        this.pack = pack;
    }

    public Double getNetto() {
        return this.weight;
    }

    public Double getBrutto() {
        return this.weight + pack.getWeight();
    }
}
