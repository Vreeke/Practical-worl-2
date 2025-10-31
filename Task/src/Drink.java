public class Drink extends Product implements Discountable {
    private boolean isCold; // true = холодний, false = гарячий

    public Drink(String name, double price, boolean isCold) {
        super(name, price);
        this.isCold = isCold;
    }

    public boolean isCold() {
        return isCold;
    }

    @Override
    public String getInfo() {
        String temp = isCold ? "cold" : "hot";
        return getName() + " [" + temp + "] - " + getPrice() + " UAH";
    }

    @Override
    public double applyDiscount(double percent) {
        double price = getPrice();
        double newPrice = price - (price * percent / 100.0);
        return newPrice;
    }
}