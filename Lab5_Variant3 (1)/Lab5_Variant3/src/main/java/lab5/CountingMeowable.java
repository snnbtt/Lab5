package lab5;

public class CountingMeowable implements Meowable {
    private final Meowable original;
    private int meowCount;

    public CountingMeowable(Meowable original) {
        if (original == null) throw new IllegalArgumentException("Объект для подсчёта не должен быть null.");
        this.original = original;
    }

    @Override
    public void meow() {
        original.meow();
        meowCount++;
    }

    public int getMeowCount() { return meowCount; }

    @Override
    public String toString() {
        return "Счётчик мяуканий: " + meowCount;
    }
}
