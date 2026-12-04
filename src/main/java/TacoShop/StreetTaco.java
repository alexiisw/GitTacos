package TacoShop;

public class StreetTaco extends Taco {

    public StreetTaco() {

        super(
                TacoSize.THREE_TACO_PLATE,
                ShellType.CORN);

        setMeat(MeatType.CARNE_ASADA);

        addTopping("Onions");
        addTopping("Cilantro");

        addSauce("Salsa Verde");
    }
}
