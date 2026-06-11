import java.util.*;

class Product {
    int id;
    String name;
    double price;
    int stock;
    int sold;
    int votes;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.sold = 0;
        this.votes = 0;
    }
}

public class Vending_Machine{

    static ArrayList<Product> products = new ArrayList<>();
    static ArrayList<String> purchaseHistory = new ArrayList<>();

    static String customerName;
    static int loyaltyPoints = 0;
    static double revenue = 0;

    static Random random = new Random();

    // ---------------- ADD PRODUCT ----------------
    static void addProduct(Scanner sc) {

        System.out.print("Product ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Product Name: ");
        String name = sc.nextLine();

        System.out.print("Price: ");
        double price = sc.nextDouble();

        System.out.print("Stock: ");
        int stock = sc.nextInt();

        products.add(new Product(id, name, price, stock));

        System.out.println("✅ Product Added Successfully!");
    }

    // ---------------- DISPLAY PRODUCTS ----------------
    static void displayProducts() {

        if (products.isEmpty()) {
            System.out.println("No Products Available!");
            return;
        }

        System.out.println("\n===== PRODUCT LIST =====");

        for (Product p : products) {

            double displayPrice = p.price;

            if (p.stock <= 3)
                displayPrice = p.price * 1.10;

            System.out.println(
                    "ID: " + p.id +
                    " | Name: " + p.name +
                    " | Price: ₹" + displayPrice +
                    " | Stock: " + p.stock +
                    " | Sold: " + p.sold +
                    " | Votes: " + p.votes);
        }
    }

    // ---------------- SEARCH PRODUCT ----------------
    static void searchProduct(Scanner sc) {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Product p : products) {

            if (p.id == id) {

                System.out.println("\n✅ Product Found");
                System.out.println("Name : " + p.name);
                System.out.println("Price: ₹" + p.price);
                System.out.println("Stock: " + p.stock);

                found = true;
                break;
            }
        }

        if (!found)
            System.out.println("❌ Product Not Found");
    }

    // ---------------- BUY PRODUCT ----------------
    static void buyProduct(Scanner sc) {

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        Product selected = null;

        for (Product p : products) {

            if (p.id == id) {
                selected = p;
                break;
            }
        }

        if (selected == null) {

            System.out.println("Product Not Found!");
            return;
        }

        if (selected.stock <= 0) {

            System.out.println("Out Of Stock!");
            return;
        }

        selected.stock--;
        selected.sold++;

        double finalPrice = selected.price;

        // Dynamic Pricing
        if (selected.stock <= 3) {
            finalPrice = selected.price * 1.10;
        }

        revenue += finalPrice;
        loyaltyPoints += 10;

        purchaseHistory.add(selected.name);

        System.out.println("\n✅ PURCHASE SUCCESSFUL");
        System.out.println("Customer : " + customerName);
        System.out.println("Product  : " + selected.name);
        System.out.println("Amount   : ₹" + finalPrice);
        System.out.println("Points Earned : 10");

        // Recommendation
        System.out.println("\n⭐ Recommended Product:");

        Product recommend = null;

        for (Product p : products) {

            if (p.id != selected.id) {

                if (recommend == null || p.sold > recommend.sold)
                    recommend = p;
            }
        }

        if (recommend != null)
            System.out.println(recommend.name);

        luckyWheel();
    }

    // ---------------- LUCKY WHEEL ----------------
    static void luckyWheel() {

        int reward = random.nextInt(3);

        System.out.println("\n🎡 LUCKY WHEEL");

        switch (reward) {

            case 0:
                loyaltyPoints += 20;
                System.out.println("🎉 You Won 20 Bonus Points!");
                break;

            case 1:
                System.out.println("🎉 Free Snack Reward!");
                break;

            case 2:
                System.out.println("🙂 Better Luck Next Time!");
                break;
        }
    }

    // ---------------- BADGE ----------------
    static String getBadge() {

        if (loyaltyPoints >= 100)
            return "GOLD";

        if (loyaltyPoints >= 50)
            return "SILVER";

        return "BRONZE";
    }

    // ---------------- PURCHASE HISTORY ----------------
    static void purchaseHistory() {

        System.out.println("\n===== PURCHASE HISTORY =====");

        if (purchaseHistory.isEmpty()) {

            System.out.println("No Purchases Yet!");
            return;
        }

        for (String item : purchaseHistory)
            System.out.println(item);
    }

    // ---------------- PRODUCT VOTING ----------------
    static void voteProduct(Scanner sc) {

        System.out.print("Enter Product ID To Vote: ");
        int id = sc.nextInt();

        for (Product p : products) {

            if (p.id == id) {

                p.votes++;

                System.out.println("✅ Vote Recorded!");
                return;
            }
        }

        System.out.println("Product Not Found!");
    }

    // ---------------- PRODUCT RANKING ----------------
    static void productRanking() {

        ArrayList<Product> temp =
                new ArrayList<>(products);

        temp.sort((a, b) -> b.sold - a.sold);

        System.out.println("\n===== PRODUCT RANKING =====");

        int rank = 1;

        for (Product p : temp) {

            System.out.println(
                    rank + ". " +
                    p.name +
                    " (Sold: " +
                    p.sold + ")");

            rank++;
        }
    }

    // ---------------- REFILL PREDICTION ----------------
    static void refillPrediction() {

        System.out.println(
                "\n===== REFILL REQUIRED =====");

        boolean found = false;

        for (Product p : products) {

            if (p.stock < 2) {

                System.out.println(
                        p.name +
                        " | Stock = " +
                        p.stock);

                found = true;
            }
        }

        if (!found)
            System.out.println("No Refill Needed");
    }

    // ---------------- MOST WANTED PRODUCT ----------------
    static void mostWantedProduct() {

        Product best = null;

        for (Product p : products) {

            if (best == null ||
                    p.votes > best.votes)
                best = p;
        }

        if (best != null) {

            System.out.println(
                    "\n🔥 Most Wanted Product: "
                            + best.name +
                            " (" + best.votes +
                            " Votes)");
        }
    }

    // ---------------- DASHBOARD ----------------
    static void dashboard() {

        int totalStock = 0;

        Product mostSold = null;

        for (Product p : products) {

            totalStock += p.stock;

            if (mostSold == null ||
                    p.sold > mostSold.sold)
                mostSold = p;
        }

        System.out.println("\n===== DASHBOARD =====");

        System.out.println(
                "Customer Name : "
                        + customerName);

        System.out.println(
                "Products : "
                        + products.size());

        System.out.println(
                "Total Stock : "
                        + totalStock);

        System.out.println(
                "Revenue : ₹"
                        + revenue);

        System.out.println(
                "Loyalty Points : "
                        + loyaltyPoints);

        System.out.println(
                "Badge : "
                        + getBadge());

        if (mostSold != null) {

            System.out.println(
                    "Most Sold Product : "
                            + mostSold.name);
        }

        mostWantedProduct();
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(
                "===== SMART VENDING MACHINE =====");

        System.out.print(
                "Enter Customer Name: ");

        customerName = sc.nextLine();

        while (true) {

            System.out.println(
                    "\n==============================");

            System.out.println(
                    "1. Add Product");

            System.out.println(
                    "2. Display Products");

            System.out.println(
                    "3. Buy Product");

            System.out.println(
                    "4. Search Product");

            System.out.println(
                    "5. Vote Product");

            System.out.println(
                    "6. Purchase History");

            System.out.println(
                    "7. Product Ranking");

            System.out.println(
                    "8. Dashboard");

            System.out.println(
                    "9. Refill Prediction");

            System.out.println(
                    "10. Exit");

            System.out.print(
                    "Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addProduct(sc);
                    break;

                case 2:
                    displayProducts();
                    break;

                case 3:
                    buyProduct(sc);
                    break;

                case 4:
                    searchProduct(sc);
                    break;

                case 5:
                    voteProduct(sc);
                    break;

                case 6:
                    purchaseHistory();
                    break;

                case 7:
                    productRanking();
                    break;

                case 8:
                    dashboard();
                    break;

                case 9:
                    refillPrediction();
                    break;

                case 10:
                    System.out.println(
                            "Thank You!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println(
                            "Invalid Choice!");
            }
        }
    }
}