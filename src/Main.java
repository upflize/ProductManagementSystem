public class Main {
    public static void main(String[] args) {
        Product[] products = new Product[5];

        products[0] = new Product();
        products[0].setName("Kettle");
        products[0].setCategory("Kitchen");
        products[0].setPrice(12990.0);

        products[1] = new Product("Tent", "Camping", 56000.0);

        products[2] = new Product();
        products[2].setName("Football");
        products[2].setCategory("Sports");
        products[2].setPrice(7800.0);

        products[3] = new Product("Watercolor Set", "Art", 6400.0);
        products[4] = new Product("Basil Seeds", "Garden", 850.0);

        System.out.println("===== PRODUCT MANAGEMENT SYSTEM =====");
        for (Product product : products) {
            System.out.println(product);
        }
    }
}
