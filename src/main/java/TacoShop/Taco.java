package TacoShop;

public class Taco extends TacoBase {

    public Taco(
            TacoSize size,
            ShellType shell) {

        super(size, shell);
    }

    @Override
    public double calculatePrice() {

        double price = 0;

        switch (getSize()) {

            case SINGLE_TACO:
                price = 3.50;
                break;

            case THREE_TACO_PLATE:
                price = 5.00;
                break;
        }

        if (getMeat() != null) {

            switch (getSize()) {

                case SINGLE_TACO:
                    price += 1.00;
                    if (hasExtraMeat()) price += .50;
                    break;

                case THREE_TACO_PLATE:
                    price += 2.00;
                    if (hasExtraMeat()) price += 1.00;
                    break;
            }
        }

        if (getCheese() != null) {

            switch (getSize()) {

                case SINGLE_TACO:
                    price += .75;
                    if (hasExtraCheese()) price += .30;
                    break;

                case THREE_TACO_PLATE:
                    price += 1.50;
                    if (hasExtraCheese()) price += .60;
                    break;
            }
        }

        return price;
    }

    @Override
    public String getReceiptDetails() {

        return """
            Taco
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