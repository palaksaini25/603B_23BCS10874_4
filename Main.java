import java.util.Scanner;

class Product {
    int id;
    int nameCode;
    double price;

    // Constructor
    Product(int id, int nameCode, double price) {
        this.id = id;
        this.nameCode = nameCode;
        this.price = price;
    }

    // Method to display product details
    void display() {
        System.out.println("Product ID: " + id);
        System.out.println("Product Name Code: " + nameCode);
        System.out.println("Product Price: " + price);
    }
}

public class ProductDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Product ID: ");
        int id = sc.nextInt();

        System.out.print("Enter Product Name Code: ");
        int nameCode = sc.nextInt();

        System.out.print("Enter Product Price: ");
        double price = sc.nextDouble();

        // Create object
        Product p = new Product(id, nameCode, price);

        // Display details
        p.display();

        sc.close();
    }
}
