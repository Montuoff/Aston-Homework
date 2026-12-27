package lesson6.block1;

import java.util.Map;

public class Student {
    private final String name;
    private final String group;
    private int course;
    private final Map<String, Integer> grades; // предмет -> оценка

    public Student(String name, String group, int course, Map<String, Integer> grades) {
        this.name = name;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    public String getName() {
        return name;
    }

    public String getGroup() {
        return group;
    }

    public int getCourse() {
        return course;
    }

    public double getAverageGrade() {
        return grades.values().stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
    }

    public void moveToNextCourse() {
        course++;
    }
}
