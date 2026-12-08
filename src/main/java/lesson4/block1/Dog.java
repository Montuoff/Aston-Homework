package lesson4.block1;

public class Dog extends Animal {
    private static final int MAX_RUN = 500;
    private static final int MAX_SWIM = 10;

    private static int dogCount = 0;

    public Dog(String name) {
        super(name, MAX_RUN, MAX_SWIM);
        dogCount++;
    }

    public static int getDogCount() {
        return dogCount;
    }
}