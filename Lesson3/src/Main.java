public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Hair dryer", "01.02.2025", "Xpiod.", "China", 5000, true);
        productsArray[1] = new Product("Hair straightener", "15.09.2024", "Ridos", "Russia", 6500, false);
        productsArray[2] = new Product("Iron", "10.05.2024", "Goter", "Japan", 12000, true);
        productsArray[3] = new Product("Coffee machine", "20.03.2024", "Poimn", "Sweden", 9000, false);
        productsArray[4] = new Product("Vacuum cleaner", "05.11.2024", "Afger", "France", 2500, true);

        System.out.println("Product list");
        for (Product product : productsArray) {
            product.printInfo();
        }

        System.out.println("Park attractions");
        Park park = new Park("Super Park");
        Park.Attraction carousel = park.new Attraction("Carousel", "10:00 - 22:00", 300);
        Park.Attraction maze = park.new Attraction("Maze", "10:00 - 22:00", 300);

        carousel.printInfo();
        maze.printInfo();
    }
}