package lesson4.block1;

public class Main {
    public static void main(String[] args) {
        Dog dogBobik = new Dog("Бобик");
        Cat catBarsik = new Cat("Барсик", 10);

        dogBobik.run(150);
        dogBobik.run(600);
        dogBobik.swim(5);
        dogBobik.swim(20);
        catBarsik.run(150);
        catBarsik.run(250);
        catBarsik.swim(5);

        System.out.println();
        Cat[] cats = {
                catBarsik,
                new Cat("Мурзик", 15),
                new Cat("Рыжик", 5)
        };
        Bowl bowl = new Bowl(20);

        feedAll(cats, bowl);
        printSatiety(cats);
        System.out.println("Остаток в миске: " + bowl.getFood() + " ед.");

        System.out.println();
        bowl.addFood(20);
        feedAll(cats, bowl);
        printSatiety(cats);
        System.out.println("Остаток в миске: " + bowl.getFood() + " ед.");

        System.out.println();
        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Котов: " + Cat.getCatCount());
        System.out.println("Собак: " + Dog.getDogCount());
    }

    private static void feedAll(Cat[] cats, Bowl bowl) {
        for (Cat cat : cats) {
            cat.eat(bowl);
        }
    }

    private static void printSatiety(Cat[] cats) {
        for (Cat cat : cats) {
            System.out.println(cat.getName() + ": сытость = " + cat.isSatiety());
        }
    }
}
