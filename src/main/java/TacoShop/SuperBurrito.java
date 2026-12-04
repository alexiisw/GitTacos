package TacoShop;

public class SuperBurrito extends Burrito {

    public SuperBurrito() {

        super(ShellType.FLOUR);

        setMeat(MeatType.CARNITAS);

        setCheese(CheeseType.CHEDDAR);

        addTopping("Pico De Gallo");
        addTopping("Lettuce");
        addTopping("Tomatoes");

        setCoveredInSalsa(true);
    }
}
