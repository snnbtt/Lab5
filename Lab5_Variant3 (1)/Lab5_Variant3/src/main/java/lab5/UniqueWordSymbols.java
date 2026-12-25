package lab5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.Set;

public class UniqueWordSymbols {
    private final Path filePath;

    public UniqueWordSymbols(Path filePath) { this.filePath = filePath; }

    public Set<Character> findSymbolsInExactlyOneWord() throws IOException {
        String text = Files.readString(filePath).toLowerCase();
        Map<Character, Integer> wordCounts = new HashMap<>();
        String[] words = text.split("\\s+");
        for (String word : words) {
            if (word.isBlank()) continue;
            Set<Character> symbolsInCurrentWord = new TreeSet<>();
            for (char symbol : word.toCharArray()) {
                if (!Character.isWhitespace(symbol)) symbolsInCurrentWord.add(symbol);
            }
            for (char symbol : symbolsInCurrentWord) {
                wordCounts.put(symbol, wordCounts.getOrDefault(symbol, 0) + 1);
            }
        }
        Set<Character> result = new TreeSet<>();
        for (Map.Entry<Character, Integer> entry : wordCounts.entrySet()) {
            if (entry.getValue() == 1) result.add(entry.getKey());
        }
        return result;
    }

    @Override
    public String toString() { return "Поиск символов в файле: " + filePath; }
}
