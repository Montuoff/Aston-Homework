package lesson4.block1;

public abstract class Animal {
    private static int animalCount = 0;

    private final String name;
    private final int maxRunDistance;
    private final int maxSwimDistance; // 0 означает, что животное не умеет плавать

    protected Animal(String name, int maxRunDistance, int maxSwimDistance) {
        this.name = name;
        this.maxRunDistance = maxRunDistance;
        this.maxSwimDistance = maxSwimDistance;
        animalCount++;
    }

    public void run(int distance) {
        if (distance <= 0) {
            System.out.println("Длина препятствия должна быть положительной.");
        } else if (distance > maxRunDistance) {
            System.out.println(name + " не может пробежать " + distance
                    + " м. (максимум " + maxRunDistance + " м.)");
        } else {
            System.out.println(name + " пробежал " + distance + " м.");
        }
    }

    public void swim(int distance) {
        if (maxSwimDistance == 0) {
            System.out.println(name + " не умеет плавать.");
        } else if (distance <= 0) {
            System.out.println("Длина препятствия должна быть положительной.");
        } else if (distance > maxSwimDistance) {
            System.out.println(name + " не может проплыть " + distance
                    + " м. (максимум " + maxSwimDistance + " м.)");
        } else {
            System.out.println(name + " проплыл " + distance + " м.");
        }
    }

    public String getName() {
        return name;
    }

    public static int getAnimalCount() {
        return animalCount;
    }
}