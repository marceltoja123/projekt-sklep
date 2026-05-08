package projekt_sklep;

import java.util.ArrayList;
import java.util.List;

public class Cart {
    

    ArrayList<Product>products = new ArrayList<>();

    public void add(Product product){
        products.add(product);
    }

    public void remove(Product product){
        products.remove(product);
    }

    public List<Product> getProducts(){
        return products;

    }

}
