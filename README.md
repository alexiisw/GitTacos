# 🌮 Git Taco – Point of Sale Application

## ✨ Application Features

### 🏠 Home Screen
- Start a new customer order.
- Exit the application.
- Continue accepting orders until the user chooses to exit.

### 🌮 Taco & Burrito Customization
Customers can customize their orders by selecting:

- **Taco Size:** Single Taco, 3-Taco Plate, or Burrito.
- **Shell Type:** Corn, Flour, Hard Shell, or Bowl.
- **Meat:** Carne Asada, Al Pastor, Carnitas, Pollo, Chorizo, or Pescado.
- **Cheese:** Queso Fresco, Oaxaca, Cotija, or Cheddar.
- **Regular Toppings:** Lettuce, Cilantro, Onions, Tomatoes, Jalapeños, Radishes, Pico de Gallo, Guacamole, and Corn.
- **Sauces:** Salsa Verde, Salsa Roja, Chipotle, Habanero, and Extra Hot.
- **Extra Toppings:** Customers can request additional quantities of toppings.
- **Salsa & Queso:** Customers can choose to have their taco or burrito covered.

Premium toppings, including meat and cheese, have additional costs.

### 🥤 Additional Products
Customers can also add:

- Drinks in Small, Medium, or Large sizes.
- Chips & Salsa with their choice of salsa.

### 🛒 Order Management
- Add multiple tacos, drinks, and chips & salsa to an order.
- Display the most recently added items last.
- Review all order details before checkout.
- Calculate the total order price.
- Confirm or cancel an order.

### 🧾 Receipt Generation
After checkout, customers can confirm their order and generate a receipt.

Each completed order is saved as an individual text file in the `receipts` folder.

Receipt filenames follow this format:

`yyyyMMdd-HHmmss.txt`

Example:

`20230329-121523.txt`

Each receipt contains the order details and total cost.

## 🏗️ Object-Oriented Design

This project makes extensive use of Object-Oriented Programming principles.

### OOP Concepts

| Concept | Application |
|---|---|
| Encapsulation | Classes manage their own properties and behavior. |
| Inheritance | Signature tacos inherit common functionality from the Taco base class. |
| Polymorphism | Different taco types can share a common parent type while providing specialized behavior. |
| Abstraction | TacoBase provides shared functionality for taco-related products. |
| Enums | Represent fixed choices such as shell types, meat types, cheese types, and taco sizes. |

### Class Structure

The application is organized around the following main classes and enums:

**Core Application**
- `Main` – Application entry point.
- `Menu` – Manages the application menu.
- `MenuItem` – Represents menu items.
- `Order` – Manages customer orders.
- `Receipt` – Handles receipt information.

**Taco Classes**
- `TacoBase` – Shared foundation for taco products.
- `Taco` – Represents a customizable taco.
- `Burrito` – Represents a burrito.
- `StreetTaco` – Signature street taco.
- `SuperBurrito` – Signature super burrito.

**Additional Products**
- `Drink` – Represents drink orders.
- `ChipsAndSalsa` – Represents chips and salsa orders.

**Enums**
- `CheeseType`
- `MeatType`
- `ShellType`
- `TacoSize`
- `DrinkSize`

## 📁 Project Structure

The project follows the standard Maven directory structure.

```text
GitTacos/
│
├── .idea/
├── .mvn/
│
├── src/
│   └── main/
│       └── java/
│           └── TacoShop/
│               ├── Main.java
│               ├── Menu.java
│               ├── MenuItem.java
│               ├── Order.java
│               ├── Receipt.java
│               │
│               ├── TacoBase.java
│               ├── Taco.java
│               ├── Burrito.java
│               ├── StreetTaco.java
│               ├── SuperBurrito.java
│               │
│               ├── Drink.java
│               ├── ChipsAndSalsa.java
│               │
│               ├── CheeseType.java
│               ├── MeatType.java
│               ├── ShellType.java
│               ├── TacoSize.java
│               ├── DrinkSize.java
│               │
│               └── layout
│
├── receipts/
├── pom.xml
└── README.md

💰 Menu Pricing

Taco & Burrito Base Prices

Product

Single Taco

3-Taco Plate

Burrito

Corn Shell

$3.50

$5.00

$8.50

Flour Shell

$3.50

$5.00

$8.50

Hard Shell

$3.50

$5.00

$8.50

Bowl

$3.50

$5.00

$8.50

Premium Toppings

Topping

Single

3-Taco Plate

Burrito

Meat

$1.00

$2.00

$3.00

Extra Meat

$0.50

$1.00

$1.50

Cheese

$0.75

$1.50

$2.25

Extra Cheese

$0.30

$0.60

$0.90

Regular toppings and sauces are included in the base price.

Drinks & Sides

Product

Price

Small Drink

$2.00

Medium Drink

$2.50

Large Drink

$3.00

Chips & Salsa

$1.50

🚀 Getting Started

Prerequisites

Java Development Kit (JDK)

IntelliJ IDEA or another Java IDE

Maven

Git

Installation

Clone the repository:

git clone <YOUR-GITHUB-REPOSITORY-URL>

Open the project in IntelliJ IDEA.

Allow Maven to load the project and its configuration.

Navigate to:

src/main/java/TacoShop/Main.java

Run the Main class.

Follow the application prompts to create and complete customer orders.

📸 Application Screenshots

Screenshots of the application will be added here.

Home Screen

Add screenshot of the application home screen.

Taco Customization

Add screenshot of the taco customization process.

Order Summary

Add screenshot showing the completed order and total price.

Generated Receipt

Add screenshot of a generated receipt.

⭐ Bonus Features

The project also includes signature taco concepts using inheritance:

Street Taco

3-Taco Plate

Corn Tortillas

Carne Asada

Onions

Cilantro

Salsa Verde

Lime Wedges

Super Burrito

Burrito

Flour Tortilla

Carnitas

Cheddar

Pico de Gallo

Lettuce

Tomatoes

Covered in salsa and queso

These signature products provide customers with ready-made combinations that can be customized further.

🛠️ Technologies Used

Java

Object-Oriented Programming

Maven

IntelliJ IDEA

Git & GitHub

🎓 Learning Outcomes

This capstone project demonstrates practical application of Java programming and OOP concepts, including:

Designing classes and relationships.

Applying inheritance and polymorphism.

Using enums to represent predefined options.

Encapsulating data and behavior.

Managing collections of different order items.

Implementing business logic and price calculations.

Working with file handling to generate receipts.

Structuring a maintainable Java application.

👨‍💻 Author

Developed as part of the Java programming capstone project.

Project: TACO-licious POS Application
Repository: GitTacos
GUI Version
Database Storage
Author
Alexis Williams
