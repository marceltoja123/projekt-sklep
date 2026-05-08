package projekt_sklep;

public class Main {
    public static void main(String[] args) {
        
        Product p1 = new Product("Mleko", 4.99);
        Product p2 = new Product("Szynka 100g", 20.57);
        Product p3 = new Product("Ser 100g", 21.65);

        Cart cart = new Cart();

        ShopService shopService = new ShopService(cart);

        shopService.addToCart(p1);
        shopService.addToCart(p2);
        shopService.addToCart(p3);

        System.out.println("Produkty w koszyku: ");
        for(Product p : cart.getProducts()){
            System.out.println("- " + p.getName() + " : " + p.getPrice());
        }

        System.out.println("\n Suma:"+ shopService.calculateTotal());
    }
}
