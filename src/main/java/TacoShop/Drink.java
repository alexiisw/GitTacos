package TacoShop;

public class Drink extends MenuItem {

    private DrinkSize size;
    private String flavor;

    public Drink(
            DrinkSize size,
            String flavor) {

        this.size = size;
        this.flavor = flavor;
    }

    @Override
    public double calculatePrice() {

        return switch (size) {

            case SMALL -> 2.00;
            case MEDIUM -> 2.50;
            case LARGE -> 3.00;
        };
    }

    @Override
    public String getReceiptDetails() {

        return """
                Drink
                Size: %s
                Flavor: %s
                Price: $%.2f
                """
                .formatted(size, flavor, calculatePrice());
    }
}

