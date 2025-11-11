import java.util.Collection;
import java.util.Collections;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Item item1 = new Item("2", "Book2", true, "Sanjana");
        Item item2 = new Item("3", "Book3", true, "Krishna");
        Item item3 = new Item("4", "Book4", true, "Anisha");

        Library library = new Library();

        Collections.addAll(library.items, item1,item2,item3);

        System.out.println("All elements in a library");
        library.displayItems();

        System.out.println("Adding new item");
        library.addItem();
        System.out.println("new item list after adding the new item");
        library.displayItems();

        Item item = library.items.getFirst();
        System.out.println("Borrowing an item");
        item.borrowItem("1");

        System.out.println("Again trying to Borrow the same item exception would occur");
        item.borrowItem("1");

        System.out.println("Returning an item");
        item.returnItem("1");

        System.out.println("Invalid User trying to Return an item");
        item.returnItem("2");



    }
}