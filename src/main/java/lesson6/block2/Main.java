package lesson6.block2;

public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();
        phoneBook.add("Иванов", "+7 900 111-11-11");
        phoneBook.add("Петров", "+7 900 222-22-22");
        phoneBook.add("Иванов", "+7 900 333-33-33");

        System.out.println("Иванов: " + phoneBook.get("Иванов"));
        System.out.println("Петров: " + phoneBook.get("Петров"));
        System.out.println("Сидоров: " + phoneBook.get("Сидоров"));
    }
}
