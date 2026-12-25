package lab5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreamPriceAnalyzer {
    private final Path filePath;

    public CreamPriceAnalyzer(Path filePath) { this.filePath = filePath; }

    public Map<Integer, Integer> countCheapestShops() throws IOException {
        List<String> lines = Files.readAllLines(filePath);
        if (lines.isEmpty()) throw new IllegalArgumentException("Файл пуст.");
        int n = Integer.parseInt(lines.get(0).trim());
        if (n < 0 || lines.size() - 1 < n) throw new IllegalArgumentException("Некорректное количество магазинов в файле.");

        Map<Integer, Integer> minPrices = new HashMap<>();
        Map<Integer, Integer> counts = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            String[] parts = lines.get(i).trim().split("\\s+");
            if (parts.length != 4) throw new IllegalArgumentException("Неверная строка в файле: " + lines.get(i));
            CreamShop shop = new CreamShop(parts[0], parts[1], Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
            int fat = shop.getFatPercent();
            int price = shop.getPrice();
            if (!minPrices.containsKey(fat) || price < minPrices.get(fat)) {
                minPrices.put(fat, price);
                counts.put(fat, 1);
            } else if (price == minPrices.get(fat)) {
                counts.put(fat, counts.get(fat) + 1);
            }
        }
        Map<Integer, Integer> result = new HashMap<>();
        for (int fat : new int[]{15, 20, 25}) result.put(fat, counts.getOrDefault(fat, 0));
        return result;
    }

    @Override
    public String toString() { return "Анализ цен на сметану из файла: " + filePath; }
}
