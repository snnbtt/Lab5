package lab5;

import java.util.ArrayList;
import java.util.List;

public class ConsecutiveUniqueList {
    private final List<Integer> values;

    public ConsecutiveUniqueList(List<Integer> values) {
        if (values == null) throw new IllegalArgumentException("Список не должен быть null.");
        this.values = new ArrayList<>(values);
    }

    public List<Integer> removeConsecutiveDuplicates() {
        List<Integer> result = new ArrayList<>();
        for (Integer value : values) {
            if (result.isEmpty() || !result.get(result.size() - 1).equals(value)) {
                result.add(value);
            }
        }
        return result;
    }

    @Override
    public String toString() { return "Исходный список: " + values; }
}
