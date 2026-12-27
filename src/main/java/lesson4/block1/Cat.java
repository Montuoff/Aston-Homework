package lesson4.block1;

public class Cat extends Animal {
    private static final int MAX_RUN = 200;
    private static final int MAX_SWIM = 0; // коты не плавают

    private static int catCount = 0;

    private final int appetite;
    private boolean satiety = false; // при создании кот голоден

    public Cat(String name, int appetite) {
        super(name, MAX_RUN, MAX_SWIM);
        if (appetite <= 0) {
            throw new IllegalArgumentException("Аппетит должен быть положительным");
        }
        this.appetite = appetite;
        catCount++;
    }

    public void eat(Bowl bowl) {
        if (satiety) {
            System.out.println(getName() + " уже сыт.");
        } else if (bowl.takeFood(appetite)) {
            satiety = true;
            System.out.println(getName() + " съел " + appetite + " ед. еды.");
        } else {
            System.out.println(getName() + " не тронул еду: нужно " + appetite
                    + " ед., а в миске " + bowl.getFood() + " ед.");
        }
    }

    public boolean isSatiety() {
        return satiety;
    }

    public static int getCatCount() {
        return catCount;
    }
}