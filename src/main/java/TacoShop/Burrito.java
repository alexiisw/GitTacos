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
                Shell: %s
                Meat: %s
                Cheese: %s
                Price: $%.2f
                """
                .formatted(getShell(), getMeat(), getCheese(), calculatePrice());
    }
}
