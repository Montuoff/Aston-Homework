package lesson3;

public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];

        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16", "15.01.2025",
                "Apple Inc.", "China", 4999, false);
        productsArray[2] = new Product("Xiaomi 15", "10.03.2025",
                "Xiaomi Corp.", "China", 3299, false);
        productsArray[3] = new Product("Google Pixel 9", "20.11.2024",
                "Google LLC", "Vietnam", 3799, true);
        productsArray[4] = new Product("Sony PlayStation 5", "05.12.2024",
                "Sony Corp.", "Japan", 150000, false);

        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].printInfo();
        }

        Park park = new Park("Парк Горького");
        Park.Attraction wheel = park.new Attraction("Колесо обозрения", "10:00-22:00", 500);;
        wheel.printInfo();
    }
}