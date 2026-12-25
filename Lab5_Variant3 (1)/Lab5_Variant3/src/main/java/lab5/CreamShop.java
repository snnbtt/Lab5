package lab5;

public class CreamShop {
    private final String company;
    private final String street;
    private final int fatPercent;
    private final int price;

    public CreamShop(String company, String street, int fatPercent, int price) {
        if (company == null || company.isBlank() || street == null || street.isBlank())
            throw new IllegalArgumentException("Название фирмы и улица не должны быть пустыми.");
        if (fatPercent != 15 && fatPercent != 20 && fatPercent != 25)
            throw new IllegalArgumentException("Жирность должна быть 15, 20 или 25.");
        if (price < 2000 || price > 5000)
            throw new IllegalArgumentException("Цена должна быть в диапазоне от 2000 до 5000 копеек.");
        this.company = company;
        this.street = street;
        this.fatPercent = fatPercent;
        this.price = price;
    }

    public int getFatPercent() { return fatPercent; }
    public int getPrice() { return price; }

    @Override
    public String toString() {
        return company + " " + street + " " + fatPercent + " " + price;
    }
}
