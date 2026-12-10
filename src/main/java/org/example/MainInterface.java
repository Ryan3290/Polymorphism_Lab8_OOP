package org.example;
import java.util.ArrayList;

public class MainInterface {
    public static void main(String[] args) {
        ArrayList<Printable> items = new ArrayList<>();
        items.add(new Book("Java Programming", 45.00, "John Smith"));
        items.add(new Invoice("INV-1001", 75.0));
        items.add(new Book("OOP Explained", 30.00, "Jane Murphy"));
        items.add (new Customer("John Smith", "john@example.com"));
        DisplayService service = new DisplayService();
        service.displayAll(items);
    }
}
