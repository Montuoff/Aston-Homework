package lesson4.block2;

public class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(5, "Красный", "Чёрный");

        Rectangle rectangle = new Rectangle(10, 5, "Синий", "Белый"
        );

        Triangle triangle = new Triangle(3, 4, 5, "Зелёный", "Чёрный"
        );

        System.out.println("КРУГ");
        circle.printInfo();

        System.out.println("ПРЯМОУГОЛЬНИК");
        rectangle.printInfo();

        System.out.println("ТРЕУГОЛЬНИК");
        triangle.printInfo();
    }
}