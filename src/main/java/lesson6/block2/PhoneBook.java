package lesson6.block2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private final Map<String, List<String>> records = new HashMap<>();

    public void add(String surname, String phone) {
        records.computeIfAbsent(surname, key -> new ArrayList<>()).add(phone);
    }

    public List<String> get(String surname) {
        return new ArrayList<>(records.getOrDefault(surname, List.of()));
    }
}