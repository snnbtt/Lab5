package lab5;

public class CachedFraction implements FractionOperations {
    private final Fraction original;
    private Double cachedValue;

    public CachedFraction(Fraction original) {
        if (original == null) throw new IllegalArgumentException("Дробь не должна быть null.");
        this.original = original;
    }

    @Override
    public double getRealValue() {
        if (cachedValue == null) {
            cachedValue = original.getRealValue();
            System.out.println("Вычисляем значение дроби и сохраняем его в кэш.");
        } else {
            System.out.println("Берём значение дроби из кэша.");
        }
        return cachedValue;
    }

    @Override
    public void setNumerator(int numerator) {
        original.setNumerator(numerator);
        cachedValue = null;
    }

    @Override
    public void setDenominator(int denominator) {
        original.setDenominator(denominator);
        cachedValue = null;
    }

    @Override
    public String toString() {
        return "Кэшируемая дробь: " + original;
    }
}
