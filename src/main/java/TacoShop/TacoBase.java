package TacoShop;

import java.util.ArrayList;

import java.util.ArrayList;

public abstract class TacoBase extends MenuItem {

    private final TacoSize size;
    private final ShellType shell;

    private MeatType meat;
    private boolean extraMeat;

    private CheeseType cheese;
    private boolean extraCheese;

    private ArrayList<String> toppings;
    private ArrayList<String> sauces;

    private boolean coveredInQueso;
    private boolean coveredInSalsa;

    public TacoBase(TacoSize size, ShellType shell) {
        this.size = size;
        this.shell = shell;

        toppings = new ArrayList<>();
        sauces = new ArrayList<>();
    }

    // Getters

    public TacoSize getSize() {
        return size;
    }

    public ShellType getShell() {
        return shell;
    }

    public MeatType getMeat() {
        return meat;
    }

    public CheeseType getCheese() {
        return cheese;
    }

    public boolean hasExtraMeat() {
        return extraMeat;
    }

    public boolean hasExtraCheese() {
        return extraCheese;
    }

    public ArrayList<String> getToppings() {
        return toppings;
    }

    public ArrayList<String> getSauces() {
        return sauces;
    }

    public boolean isCoveredInQueso() {
        return coveredInQueso;
    }

    public boolean isCoveredInSalsa() {
        return coveredInSalsa;
    }

    // Setters

    public void setMeat(MeatType meat) {
        this.meat = meat;
    }

    public void setCheese(CheeseType cheese) {
        this.cheese = cheese;
    }

    public void setExtraMeat(boolean extraMeat) {
        this.extraMeat = extraMeat;
    }

    public void setExtraCheese(boolean extraCheese) {
        this.extraCheese = extraCheese;
    }

    public void setCoveredInQueso(boolean coveredInQueso) {
        this.coveredInQueso = coveredInQueso;
    }

    public void setCoveredInSalsa(boolean coveredInSalsa) {
        this.coveredInSalsa = coveredInSalsa;
    }

    // Helper methods

    public void addTopping(String topping) {
        toppings.add(topping);
    }

    public void addSauce(String sauce) {
        sauces.add(sauce);
    }
}