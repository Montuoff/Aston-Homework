package lesson4.block1;

public class Bowl {
    private int food;

    public Bowl(int food) {
        if (food < 0) {
            throw new IllegalArgumentException("Количество еды не может быть отрицательным");
        }
        this.food = food;
    }

    public boolean takeFood(int amount) {
        if (amount <= 0 || amount > food) {
            return false;
        }
        food -= amount;
        return true;
    }

    public void addFood(int amount) {
        if (amount <= 0) {
            System.out.println("Добавить можно только положительное количество еды.");
            return;
        }
        if (amount > Integer.MAX_VALUE - food) {
            System.out.println("Столько еды в миску не поместится.");
            return;
        }
        food += amount;
        System.out.println("В миску добавили " + amount + " ед. еды.");
    }

    public int getFood() {
        return food;
    }
}