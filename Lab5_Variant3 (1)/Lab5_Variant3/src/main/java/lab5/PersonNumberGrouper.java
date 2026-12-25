package lab5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PersonNumberGrouper {
    private final Path filePath;

    public PersonNumberGrouper(Path filePath) { this.filePath = filePath; }

    public Map<Integer, List<String>> groupPeopleByNumber() throws IOException {
        try (Stream<String> lines = Files.lines(filePath)) {
            return lines
                    .map(String::trim)
                    .filter(line -> !line.isEmpty() && line.contains(":"))
                    .map(line -> line.split(":", 2))
                    .filter(parts -> parts.length == 2 && !parts[1].isBlank())
                    .map(parts -> Map.entry(normalizeName(parts[0]), Integer.parseInt(parts[1].trim())))
                    .collect(Collectors.groupingBy(
                            Map.Entry::getValue,
                            TreeMap::new,
                            Collectors.mapping(Map.Entry::getKey, Collectors.toList())
                    ));
        }
    }

    private String normalizeName(String name) {
        String lower = name.trim().toLowerCase();
        if (lower.isEmpty()) return lower;
        return lower.substring(0, 1).toUpperCase() + lower.substring(1);
    }

    @Override
    public String toString() { return "Группировка людей из файла: " + filePath; }
}
