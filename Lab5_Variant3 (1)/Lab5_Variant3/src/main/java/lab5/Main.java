package lab5;

import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        System.out.println("ЛАБОРАТОРНАЯ РАБОТА №5. ВАРИАНТ 3");

        try {
            task1();
            task2();
            task3();
            task4();
            task5();
            task6();
            task7();
            task7Second();
        } catch (Exception e) {
            System.out.println("Ошибка выполнения: " + e.getMessage());
        }
    }

    private static void task1() {
        System.out.println("\nЗадание 1. Кэширование значения дроби");
        Fraction fraction = new Fraction(-3, -4);
        CachedFraction cached = new CachedFraction(fraction);
        System.out.println(cached);
        System.out.println("Значение: " + cached.getRealValue());
        System.out.println("Повторный запрос: " + cached.getRealValue());
        cached.setNumerator(5);
        System.out.println("После изменения числителя: " + cached.getRealValue());
    }

    private static void task2() {
        System.out.println("\nЗадание 2. Подсчёт мяуканий");
        Cat cat = new Cat("Барсик");
        CountingMeowable countedCat = new CountingMeowable(cat);
        MeowingService service = new MeowingService("Уход за котами");
        service.meowsCare(countedCat, countedCat, countedCat, countedCat, countedCat);
        System.out.println(cat + " мяукал " + countedCat.getMeowCount() + " раз.");
    }

    private static void task3() {
        System.out.println("\nЗадание 3. Удаление повторов подряд");
        ConsecutiveUniqueList list = new ConsecutiveUniqueList(
                Arrays.asList(1, 1, 1, 2, 2, 3, 1, 1, 4, 4, 4));
        System.out.println(list);
        System.out.println("Результат: " + list.removeConsecutiveDuplicates());
    }

    private static void task4() throws Exception {
        System.out.println("\nЗадание 4. Минимальные цены на сметану (данные из файла)");
        CreamPriceAnalyzer analyzer = new CreamPriceAnalyzer(Path.of("data", "cream.txt"));
        Map<Integer, Integer> result = analyzer.countCheapestShops();
        System.out.println("Количество магазинов с минимальной ценой для жирности 15%, 20%, 25%:");
        System.out.println(result.get(15) + " " + result.get(20) + " " + result.get(25));
    }

    private static void task5() throws Exception {
        System.out.println("\nЗадание 5. Символы, встречающиеся ровно в одном слове");
        UniqueWordSymbols finder = new UniqueWordSymbols(Path.of("data", "text.txt"));
        System.out.println("Результат: " + finder.findSymbolsInExactlyOneWord());
    }

    private static void task6() {
        System.out.println("\nЗадание 6. Проверка соседних элементов очереди по кругу");
        Queue<Integer> queue = new ArrayDeque<>(List.of(4, 7, 2, 4));
        CircularQueueChecker checker = new CircularQueueChecker(queue);
        System.out.println(checker);
        System.out.println("Есть одинаковые соседние элементы: " + checker.hasEqualNeighbours());
    }

    private static void task7() {
        System.out.println("\nЗадание 7.1. Stream API: точки и ломаная");
        List<Point> points = List.of(
                new Point(3, -4), new Point(1, -2), new Point(2, 5),
                new Point(1, -2), new Point(4, -1));
        PointStreamProcessor processor = new PointStreamProcessor(points);
        System.out.println(processor);
        Polyline polyline = processor.createPolyline();
        System.out.println(polyline);
        if (polyline.getPoints().size() >= 2) {
            System.out.println(new Line(polyline.getPoints().get(0), polyline.getPoints().get(1)));
        }
    }

    private static void task7Second() throws Exception {
        System.out.println("\nЗадание 7.2. Stream API: группировка людей по номерам");
        PersonNumberGrouper grouper = new PersonNumberGrouper(Path.of("data", "people.txt"));
        System.out.println(grouper.groupPeopleByNumber());
    }
}
