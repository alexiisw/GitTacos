package TacoShop;

public class Burrito extends TacoBase {

    public Burrito(ShellType shell) {

        super(TacoSize.BURRITO, shell);
    }

    @Override
    public double calculatePrice() {

        double price = 8.50;

        if (getMeat() != null) {

            price += 3.00;

            if (hasExtraMeat()) {
                price += 1.50;
            }
        }

        if (getCheese() != null) {

            price += 2.25;

            if (hasExtraCheese()) {
                price += .90;
            }
        }

        return price;
    }

    @Override
    public String getReceiptDetails() {

        return """
            Burrito
            ------------------
            Size: %s
            Shell: %s
            Meat: %s
            Extra Meat: %s
            Cheese: %s
            Extra Cheese: %s
            Toppings: %s
            Sauces: %s
            Covered In Salsa: %s
            Covered In Queso: %s
            Price: $%.2f
            """
                .formatted(getSize(), getShell(), getMeat(), hasExtraMeat(), getCheese(), hasExtraCheese(),
                        getToppings(), getSauces(), isCoveredInSalsa(), isCoveredInQueso(), calculatePrice());
    }
}
