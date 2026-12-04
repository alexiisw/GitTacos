package TacoShop;

import java.util.Scanner;

public class Menu {

    public static void homeScreen() {

        Scanner read = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n========================");
            System.out.println("   GIT TACOS");
            System.out.println("========================");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.print("Select an option: ");

            int selection = read.nextInt();
            read.nextLine();

            switch (selection) {

                case 1:
                    orderScreen(read);
                    break;

                case 0:
                    running = false;
                    System.out.println("Thanks for visiting!");
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }

    public static void orderScreen(Scanner read) {

        Order order = new Order();

        boolean ordering = true;

        while (ordering) {

            System.out.println("\n========================");
            System.out.println("       ORDER MENU");
            System.out.println("========================");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Burrito");
            System.out.println("3) Add Drink");
            System.out.println("4) Add Chips & Salsa");
            System.out.println("5) Checkout");
            System.out.println("0) Cancel Order");

            System.out.print("Selection: ");

            int selection = read.nextInt();
            read.nextLine();

            switch (selection) {

                case 1:
                    addTaco(order, read);
                    break;

                case 2:
                    addBurrito(order, read);
                    break;

                case 3:
                    addDrink(order, read);
                    break;

                case 4:
                    addChipsAndSalsa(order, read);
                    break;

                case 5:
                    if (order.isEmpty()) {
                        System.out.println("Order cannot be empty.");
                        break;
                    }
                    checkout(order);
                    ordering = false;
                    break;

                case 0:
                    System.out.println("Order cancelled.");

                    ordering = false;
                    break;

                default:
                    System.out.println("Invalid selection.");
            }
        }
    }
    private static void customizeTacoBase(TacoBase item, Scanner read) {

        // Meat

        System.out.println("""
            Select Meat:
            1) Carne Asada
            2) Al Pastor
            3) Carnitas
            4) Pollo
            5) Chorizo
            6) Pescado
            """);

        int meatChoice = read.nextInt();
        read.nextLine();

        switch (meatChoice) {

            case 1 -> item.setMeat(MeatType.CARNE_ASADA);
            case 2 -> item.setMeat(MeatType.AL_PASTOR);
            case 3 -> item.setMeat(MeatType.CARNITAS);
            case 4 -> item.setMeat(MeatType.POLLO);
            case 5 -> item.setMeat(MeatType.CHORIZO);
            case 6 -> item.setMeat(MeatType.PESCADO);
        }

        System.out.print("Extra Meat? (Y/N): ");

        if (read.nextLine().equalsIgnoreCase("Y")) {
            item.setExtraMeat(true);
        }

        // Cheese

        System.out.println("""
            Select Cheese:
            1) Queso Fresco
            2) Oaxaca
            3) Cotija
            4) Cheddar
            """);

        int cheeseChoice = read.nextInt();
        read.nextLine();

        switch (cheeseChoice) {

            case 1 -> item.setCheese(CheeseType.QUESO_FRESCO);
            case 2 -> item.setCheese(CheeseType.OAXACA);
            case 3 -> item.setCheese(CheeseType.COTIJA);
            case 4 -> item.setCheese(CheeseType.CHEDDAR);
        }

        System.out.print("Extra Cheese? (Y/N): ");

        if (read.nextLine().equalsIgnoreCase("Y")) {
            item.setExtraCheese(true);
        }

        addToppings(item, read);

        addSauces(item, read);

        System.out.print("Cover with Salsa? (Y/N): ");

        item.setCoveredInSalsa(
                read.nextLine().equalsIgnoreCase("Y"));

        System.out.print("Cover with Queso? (Y/N): ");

        item.setCoveredInQueso(
                read.nextLine().equalsIgnoreCase("Y"));
    }
    private static void addTaco(Order order, Scanner read) {

        System.out.println("\n=== CREATE TACO ===");

            TacoSize size = chooseTacoSize(read);

            ShellType shell = chooseShell(read);

            Taco taco = new Taco(size, shell);

            customizeTacoBase(taco, read);

            order.addItem(taco);

            System.out.println("Taco Added!");
    }
    private static void addBurrito(Order order, Scanner read) {
        ShellType shell = chooseShell(read);

        Burrito burrito = new Burrito(shell);

        customizeTacoBase(burrito, read);

        order.addItem(burrito);

        System.out.println("Burrito Added!");

    }
    private static void addToppings(TacoBase taco, Scanner read) {

        boolean adding = true;

        while (adding) {

            System.out.println("""
                Add Topping:
                1) Lettuce
                2) Cilantro
                3) Onions
                4) Tomatoes
                5) Jalapenos
                6) Radishes
                7) Pico De Gallo
                8) Guacamole
                9) Corn
                0) Done
                """);

            int choice = read.nextInt();
            read.nextLine();

            switch (choice) {

                case 1 ->
                        taco.addTopping("Lettuce");

                case 2 ->
                        taco.addTopping("Cilantro");

                case 3 ->
                        taco.addTopping("Onions");

                case 4 ->
                        taco.addTopping("Tomatoes");

                case 5 ->
                        taco.addTopping("Jalapenos");

                case 6 ->
                        taco.addTopping("Radishes");

                case 7 ->
                        taco.addTopping("Pico De Gallo");

                case 8 ->
                        taco.addTopping("Guacamole");

                case 9 ->
                        taco.addTopping("Corn");

                case 0 ->
                        adding = false;

                default ->
                        System.out.println("Invalid Selection");
            }
        }
    }
    private static void addSauces(TacoBase taco, Scanner read) {

        boolean adding = true;

        while (adding) {

            System.out.println("""
                Add Sauce:
                1) Salsa Verde
                2) Salsa Roja
                3) Chipotle
                4) Habanero
                5) Extra Hot
                0) Done
                """);

            int choice = read.nextInt();
            read.nextLine();

            switch (choice) {

                case 1 ->
                        taco.addSauce("Salsa Verde");

                case 2 ->
                        taco.addSauce("Salsa Roja");

                case 3 ->
                        taco.addSauce("Chipotle");

                case 4 ->
                        taco.addSauce("Habanero");

                case 5 ->
                        taco.addSauce("Extra Hot");

                case 0 ->
                        adding = false;

                default ->
                        System.out.println("Invalid Selection");
            }
        }
    }
    private static TacoSize chooseTacoSize(Scanner read) {

        System.out.println("""
            Select Size:
            1) Single Taco
            2) 3-Taco Plate
            """);

        int choice = read.nextInt();
        read.nextLine();

        switch (choice) {

            case 1:
                return TacoSize.SINGLE_TACO;

            case 2:
                return TacoSize.THREE_TACO_PLATE;

            default:
                System.out.println("Invalid selection. Defaulting to Single Taco.");

                return TacoSize.SINGLE_TACO;
        }
    }
    private static ShellType chooseShell(Scanner read) {

        System.out.println("""
            Select Shell:
            1) Corn
            2) Flour
            3) Hard Shell
            4) Bowl
            """);

        int choice = read.nextInt();
        read.nextLine();

        switch (choice) {

            case 1:
                return ShellType.CORN;

            case 2:
                return ShellType.FLOUR;

            case 3:
                return ShellType.HARD_SHELL;

            case 4:
                return ShellType.BOWL;

            default:
                System.out.println(
                        "Invalid selection. Defaulting to Corn.");

                return ShellType.CORN;
        }
    }
    private static void addDrink(Order order, Scanner read) {

        Drink drink = new Drink(DrinkSize.MEDIUM, "Coke");

        order.addItem(drink);

        System.out.println("Drink added.");
    }
    private static void addChipsAndSalsa(Order order, Scanner read) {

        ChipsAndSalsa chips = new ChipsAndSalsa("Salsa Verde");

        order.addItem(chips);

        System.out.println("Chips & Salsa added.");
    }
    private static void checkout(Order order) {
        System.out.println("\nORDER DETAILS");

        for (MenuItem item : order.getItems()) {
            System.out.println(item.getReceiptDetails());
        }
        System.out.printf("%nTOTAL: $%.2f%n", order.getTotal());

        Receipt.generateReceipt(order);

        order.clearOrder();
    }
}
