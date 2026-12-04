package TacoShop;

public class ChipsAndSalsa extends MenuItem {

    private String salsaType;

    public ChipsAndSalsa(String salsaType) {
        this.salsaType = salsaType;
    }

    @Override
    public double calculatePrice() {
        return 1.50;
    }

    @Override
    public String getReceiptDetails() {

        return """
                Chips & Salsa
                Salsa: %s
                Price: $%.2f
                """
                .formatted(salsaType, calculatePrice());
    }
}
