package lesson6.block1;

import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Main {

    public static void removeWeakStudents(Set<Student> students) {
        students.removeIf(student -> student.getAverageGrade() < 3);
    }

    public static void promoteStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.moveToNextCourse();
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        System.out.println("Студенты " + course + " курса:");
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println("  " + student.getName());
            }
        }
    }

    public static void main(String[] args) {
        Set<Student> students = new LinkedHashSet<>();
        students.add(new Student("Иван", "А-1", 1, Map.of("Математика", 5, "Физика", 4)));
        students.add(new Student("Пётр", "А-1", 1, Map.of("Математика", 2, "Физика", 3)));
        students.add(new Student("Анна", "Б-2", 2, Map.of("Математика", 3, "Физика", 3)));

        printStudents(students, 1);
        removeWeakStudents(students);
        promoteStudents(students);
        System.out.println("После отчисления и перевода:");
        printStudents(students, 2);
        printStudents(students, 3);
    }
}
