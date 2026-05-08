package projekt_sklep;

public class ShopService {
    
private Cart cart;

public ShopService(Cart cart){
    this.cart = cart;
}

public void addToCart(Product product){
    cart.add(product);
}

public void RemovefromCart(Product product){
    cart.remove(product);
}

public double calculateTotal(){
    double sum = 0;

    for(Product p : cart.getProducts()){
        sum += p.getPrice();
    }
    return sum;
}



}
